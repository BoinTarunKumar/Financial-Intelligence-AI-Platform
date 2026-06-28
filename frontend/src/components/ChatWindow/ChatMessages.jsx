import ChatMessage from "./ChatMessage";
import TypingIndicator from "./TypingIndicator";

export default function ChatMessages({

    messages,
    loading

}) {

    return (

        <>

            {

                messages.map((message, index) => (

                    <ChatMessage

                        key={index}

                        message={message}

                    />

                ))

            }

            {

                loading && (

                    <TypingIndicator />

                )

            }

        </>

    );

}