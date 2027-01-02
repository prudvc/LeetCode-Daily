class Solution {
    public int secondHighest(String s)
    {
        int m= -1 , sm= -1 ;    // first max, second max;

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(Character.isDigit(s.charAt(i)))
            {
                int num=ch-'0';

                if(num>m)
                {
                    sm=m;
                    m=num;
                }
                else if(num<m && num>sm)
                {
                    sm=num;
                }

            }
            
        }
        return sm;
    }
}

// okay 100%