import { useState } from "react";
import LibraryButton from "./LibraryButton";

function LibraryMain() {
    const [count, setCount] = useState(0);

    function incrementNumber() {
        setCount(count + 1);
    }

    return (
        <div>
            <main>
                <h2>WELCOMING PAGE</h2>
                <LibraryButton buttonLabel="increment" buttonAction={incrementNumber} />
                <div>Increment value is {count}</div>
            </main>
        </div>
    );
}

export default LibraryMain;