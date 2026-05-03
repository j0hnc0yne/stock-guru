Generate a front-end interface for a basic chat application, add it into the existing index.html.

Requirements
* Use HTML, CSS, and JavaScript to create the interface.  Extract CSS and JS to external files.
* Bootstrap should be used for styling and layout to ensure a responsive design.
* jQuery should be used for DOM manipulation and event handling to simplify JavaScript code.
* Both Bootstrap and jQuery will be loaded from webjars packaged in the app.
* The interface should include a chat window, an input field for typing messages, and a send button.
* Sending a message will invoke the 'POST /chat' api endpoint, which will return a response that should be displayed in the chat window.
* Request and response data will be in JSON format, with a simple object that has 'message' as the key and the text of the message as the value.
* The chat window should display messages in a conversational format, with different styles for sent and received messages.
* While waiting for a reply, it should display a loading indicator in the chat window.
* Use a gray background, and blue text.  
* Use the emoji "💬" as the icon for the send button. 
* Use the emoji "🤑" for the chatbot avatar in the chat window.