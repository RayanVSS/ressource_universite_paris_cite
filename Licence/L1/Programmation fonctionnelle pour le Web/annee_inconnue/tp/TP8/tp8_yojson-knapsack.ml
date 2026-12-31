let item_example_yojson = 
  `Assoc 
    [
      ("id", `Int 1); 
      ("value", `Int 8); 
      ("weight", `Int 3)
    ]

let from_item item = 
  `Assoc 
    [
      ("id", `Int item.id); 
      ("value", `Int item.value); 
      ("weight", `Int item.weight)
    ]
    
let from_instance instance = 
  `Assoc 
    [
      ("nb_items", `Int instance.nb_items); 
      ("capacity", `Int instance.capacity); 
      ("items", `List (List.map (fun n -> (from_item n))
                         instance.items))
    ]
    
    
let from_solution solution = 
  `Assoc 
    [
      ("total_value", `Int solution.total_value); 
      ("chosen_items", `List (List.map (fun n -> `Int n)
                                solution.chosen_items))
    ]

let to_item json = 
  {
    id = Yojson.Basic.Util.to_int (Yojson.Basic.Util.member "id" json);
    value = Yojson.Basic.Util.to_int (Yojson.Basic.Util.member "value" json);
    weight = Yojson.Basic.Util.to_int (Yojson.Basic.Util.member "weight" json)
  }
  

let to_instance json = 
  {
    nb_items = Yojson.Basic.Util.to_int (Yojson.Basic.Util.member "nb_items" json);
    capacity = Yojson.Basic.Util.to_int (Yojson.Basic.Util.member "capacity" json);
    items = List.map (to_item) (Yojson.Basic.Util.to_list (Yojson.Basic.Util.member "items" json))
  }
let to_solution json = 
  {
    total_value = Yojson.Basic.Util.to_int (Yojson.Basic.Util.member "nb_items" json);
    chosen_items= List.map (fun n -> Yojson.Basic.Util.to_int n) (Yojson.Basic.Util.to_list (Yojson.Basic.Util.member "chosen_items" json))
  }
  
  
  
  
  
  
