function addTask(){
    let input = document.getElementById("TaskInput");
    let list = document.getElementById("task-list");

    if(input.value.trim() === ""){
        return;
    }

    let li = document.createElement("li");
    li.textContent = input.value;

    let delBtn = document.createElement("button");
    delBtn.textContent = "Delete";
    delBtn.style.backgroundColor = "#ef4444";

    delBtn.onclick = function(){
        li.remove();
    };

    li.appendChild(delBtn);
    list.appendChild(li);

    input.value = "";
}