package CustomSorting;

import java.util.*;

public class CustomSort {
    public static void main(String[] args) {
        int[]nums={4,5,6,4,5,4};
        HashMap<Integer,Integer>hm = new HashMap<>();

        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
        }

        List<Integer>list=new ArrayList<>(hm.keySet());
        Collections.sort(list,(a,b)-> {
            return Integer.compare(hm.get(a), hm.get(b));
        });
        System.out.println(list);
//------------------------------------------------------------------
        List<String> lists = Arrays.asList(
                "apple", "kiwi", "banana", "fig", "mango"
        );

        lists.sort((a,b)->{
            if(a.length()==b.length())
                return a.compareTo(b);
            return Integer.compare(a.length(),b.length());
        });

        System.out.println(lists);


        int k=3;
        List<Integer>list1= Arrays.asList(10,5,3,8,15);
        list1.sort((a,b)-> {
                    int diffA = a - k;
                    int diffB = b - k;
                    if(diffA==diffB)
                        return Integer.compare(a,b);
                    return Integer.compare(diffA,diffB);
                }
        );
        //if diff equals - sort on the basis of numbers value
        //else on the difference

        String s = "tree";
        Map<Character,Integer>hm1 = new HashMap<>();
        for(char ch : s.toCharArray()){
            hm1.put(ch,hm1.getOrDefault(ch,0)+1);
        }
        //t : 1 , r:1 , e:2
        List<Character>resulting = new ArrayList<>(hm1.keySet());
        resulting.sort((a,b)->{
            if(hm1.get(a).equals(hm1.get(b)))
                return Character.compare(a,b);

            return Integer.compare(hm1.get(a),hm1.get(b));
        });

        System.out.println(resulting);

//------------------------------------------------------------------

        int[]arrs = {4,4,5,5,5,6,7,7};
        //frequency Ascending and Value Descending
        Map<Integer,Integer>map = new HashMap<>();
        for(int i=0;i<arrs.length;i++){
            map.put(arrs[i],map.getOrDefault(arrs[i],0)+1);
        }

        List<Integer>sorted = new ArrayList<>(map.keySet());
        sorted.sort((a,b)->{
            if(map.get(a) == map.get(b))
                return Integer.compare(map.get(b),map.get(a));

            return Integer.compare(map.get(a),map.get(b));
        });

        List<String>str = List.of("Java","SQLs");
        List<Character>results = str.stream().flatMap(a->a.chars().mapToObj(x->(char)x)).toList();
        System.out.println("Characters:"+ results);

        
    }
}
