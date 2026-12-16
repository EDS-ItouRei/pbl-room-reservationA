(() => {
    const channel = new BroadcastChannel("reservationApp");
    const tabId = crypto.randomUUID();

    let blocked = false;
    let receivedReply = false;

    // 他のタブからのメッセージ
    channel.onmessage = function(event) {

        if (event.data.type === "CHECK_TAB") {

            if (!blocked) {
                channel.postMessage({
                    type: "TAB_EXISTS",
                    target: event.data.tabId
                });
            }
        }

        if (event.data.type === "TAB_EXISTS" &&
                event.data.target === tabId) {

            receivedReply = true;
            blockTab();
        }
    };

    // 2つ目のタブをブロック
    function blockTab() {

        if (blocked) return;

        blocked = true;

        document.body.innerHTML = `
            <div style="
                text-align:center;
                margin-top:100px;
                font-family:sans-serif;
            ">
                <h2>複数タブでの利用はできません</h2>

                <p>
                    このシステムは既に別のタブで開かれています。
                </p>

                <p>
                    元のタブをご利用ください。
                </p>
            </div>
        `;
    }

    // ページの読み込み完了後に確認
    window.addEventListener("DOMContentLoaded", () => {

        channel.postMessage({
            type: "CHECK_TAB",
            tabId: tabId
        });

    });

    // 既存タブからの返信を待つ
    setTimeout(() => {

        if (!receivedReply) {
            console.log("このタブで利用を継続します。");
        }

    }, 500);

    // ブロックされたタブからのフォーム送信を防止
    document.addEventListener("submit", function(event) {

        if (blocked) {
            event.preventDefault();
        }

    }, true);

    // ブロックされたタブからのクリックを防止
    document.addEventListener("click", function(event) {

        if (blocked) {
            event.preventDefault();
        }

    }, true);

})();