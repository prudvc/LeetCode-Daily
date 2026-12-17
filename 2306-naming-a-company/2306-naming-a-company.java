class Solution {
    public long distinctNames(String[] ideas)
    {
        Set<String>[] groups=new HashSet[26];

        for(int i=0;i<26;i++)
        {
            groups[i]=new HashSet<>();
        }

        for(String i:ideas)
        {
            int idx=i.charAt(0)-'a';
            groups[idx].add(i.substring(1));
        }

        long ans=0;

        for(int i=0;i<26;i++)
        {
            for(int j=i+1;j<26;j++)
            {
                int cc=0;                 // common count

                for(String s:groups[i])
                {
                    if(groups[j].contains(s)) cc++;
                }

               int cnt1=groups[i].size()-cc;
               int cnt2=groups[j].size()-cc;

              ans += 2L *  cnt1 * cnt2;
            }
        }     
        return ans;
    }
}

// - Group by first character.
// - Compare remaining suffixes.
// - Remove common elements.
// - Multiply the remaining counts.
// - Multiply by 2 because both arrangements are valid.

// okay 
// 100%