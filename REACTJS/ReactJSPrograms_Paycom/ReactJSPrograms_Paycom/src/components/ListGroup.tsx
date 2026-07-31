//import { Fragment } from "react/jsx-runtime";
//import { MouseEvent } from "react";

import { useState } from "react";

interface Props {
  items: string[];
  heading: string;
  onSelectedItem: (item: string) => void;
}

function ListGroup({ items, heading, onSelectedItem }: Props) {
  //const items = ["New York", "San Francisco", "Tokoyo", "London", "Paris"];

  //let items = ["New York", "San Francisco", "Tokoyo", "London", "Paris"];
  //items = [];
  //let selectedIndex = 0;
  //Hook
  const [selectedIndex, setSelectedIndex] = useState(-1);

  // function - Event handler
  //const handleClick = (event: MouseEvent) => console.log(event);

  // if (items.length === 0)
  //   return (
  //     <>
  //       <h1>List</h1>
  //       <p>No Item found</p>
  //     </>
  //   );

  //const message = items.length === 0 ? <p>No Item found</p> : null;
  // const getMessage = () => {
  //   return items.length === 0 ? <p>No Item found</p> : null;
  // };

  return (
    <>
      {/* <h1>List</h1> */}
      <h1>{heading}</h1>
      {/* {message} */}
      {/* {getMessage()} */}
      {items.length === 0 && <p>No Item found</p>}
      <ul className="list-group">
        {items.map((item, index) => (
          <li
            //className="list-group-item active"
            className={
              selectedIndex === index
                ? "list-group-item active"
                : "list-group-item"
            }
            key={item}
            //onClick={() => console.log(item, index)}
            //onClick={(event) => console.log(event)}
            //onClick={handleClick}
            //onClick={()=>{selectedIndex===index}}
            onClick={() => {
              setSelectedIndex(index);
              onSelectedItem(item);
            }}
          >
            {item}
          </li>
        ))}
      </ul>
    </>

    // <>
    //   <h1>List</h1>
    //   <ul className="list-group">
    //     <li className="list-group-item">An item</li>
    //     <li className="list-group-item">A second item</li>
    //     <li className="list-group-item">A third item</li>
    //     <li className="list-group-item">A fourth item</li>
    //     <li className="list-group-item">And a fifth one</li>
    //   </ul>
    // </>

    // <Fragment>
    //   <h1>List</h1>
    //   <ul className="list-group">
    //     <li className="list-group-item">An item</li>
    //     <li className="list-group-item">A second item</li>
    //     <li className="list-group-item">A third item</li>
    //     <li className="list-group-item">A fourth item</li>
    //     <li className="list-group-item">And a fifth one</li>
    //   </ul>
    // </Fragment>
  );
}
export default ListGroup;

// function ListGroup() {
//   return <h1>List Group</h1>;
// }

// export default ListGroup;
