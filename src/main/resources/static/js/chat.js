$(document).ready(function () {

    function appendMessage(text, type) {
        const row = $('<div>').addClass('message-row ' + type);
        const bubble = $('<div>').addClass('message-bubble');
        if (type === 'received') {
            bubble.html(text);
        } else {
            bubble.text(text);
        }

        if (type === 'received') {
            const avatar = $('<span>').addClass('avatar').text('🤑');
            row.append(avatar);
        }

        row.append(bubble);
        $('#chat-window').append(row);
        scrollToBottom();
    }

    function showLoading() {
        const avatar = $('<span>').addClass('avatar').text('🤑');
        const dots = $('<div>').addClass('loading-bubble');
        for (let i = 0; i < 3; i++) {
            dots.append($('<span>').addClass('dot'));
        }
        const row = $('<div>').addClass('message-row received').attr('id', 'loading-row');
        row.append(avatar).append(dots);
        $('#chat-window').append(row);
        scrollToBottom();
    }

    function hideLoading() {
        $('#loading-row').remove();
    }

    function scrollToBottom() {
        const win = document.getElementById('chat-window');
        win.scrollTop = win.scrollHeight;
    }

    function sendMessage() {
        const input = $('#message-input');
        const text = input.val().trim();
        if (!text) return;

        appendMessage(text, 'sent');
        input.val('');
        showLoading();

        $.ajax({
            url: '/chat',
            method: 'POST',
            contentType: 'application/json',
            data: JSON.stringify({ message: text }),
            success: function (response) {
                hideLoading();
                appendMessage(response.message, 'received');
            },
            error: function () {
                hideLoading();
                appendMessage('Sorry, something went wrong. Please try again.', 'received');
            }
        });
    }

    $('#send-btn').on('click', sendMessage);

    $('#message-input').on('keypress', function (e) {
        if (e.which === 13) sendMessage();
    });
});
