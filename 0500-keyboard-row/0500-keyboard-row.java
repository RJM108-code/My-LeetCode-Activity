class Solution 
{
    public String[] findWords(String[] words) 
    {
        String r1 = "qwertyuiopQWERTYUIOP";
        String r2 = "asdfghjklASDFGHJKL";
        String r3 = "zxcvbnmZXCVBNM";
        String choice = "";
        int l = words.length;
        ArrayList<String> a = new ArrayList<>();
        for(int i=0; i<l; i++)
        {
            String s = words[i];
            if(r1.contains(String.valueOf(s.charAt(0))))
            choice = r1;
            else if(r2.contains(String.valueOf(s.charAt(0))))
            choice = r2;
            else
            choice = r3;

            boolean contains = true;
            for(int j=1; j<s.length(); j++)
            {
                char ch = s.charAt(j);
                if(!choice.contains(String.valueOf(ch)))
                {
                    contains = false;
                    break;
                }
            }
            if(contains==true)
            a.add(s);
        }
        return a.toArray(String[]::new);

    }
}