package com.example.calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculating
{

    //1.توان 2.ضرب 3. تقسیم 4. جمع 5.تفریق

    double result(ArrayList arrayList)
    {
        ArrayList resultArrayList=arrayList;

        int[] parantez=index_parantez(resultArrayList);

        while (parantez[0]!=-1)
        {
            List subList = resultArrayList.subList(parantez[0]+1, parantez[1]);
             double resultOfSubList = doCalculate(subList);

            resultArrayList.set(parantez[0],resultOfSubList);


            for (int i=0;i<2;i++)
            {
                resultArrayList.remove(parantez[0] + 1);
            }

            parantez=index_parantez(resultArrayList);
        }

        return doCalculate(resultArrayList);
    }

    long factoryell(double inputNumber)
    {
        long result=1;
        int number=doubleToInteger(inputNumber);

        for (int i=number;i>=1;i--)
        {
            result*=i;
        }

        return result;
    }

    private double doCalculate(ArrayList inputedArr)
    {
        ArrayList arr=inputedArr;

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("|"))
            {
                double abs=(Double) arr.get(i+1);

                if ((Double)arr.get(i+1)<0)
                {
                    abs=(Double) arr.get(i+1)*(-1);

                }

                arr.set(i,abs);
                arr.remove(i+1);

                i-=1;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("^"))
            {
                double powerAnswer=Math.pow((Double) arr.get(i-1),(Double) arr.get(i+1));

                arr.set(i-1,powerAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("×"))
            {
                double mulAnswer=(Double) arr.get(i-1)*(Double)arr.get(i+1);

                arr.set(i-1,mulAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("÷"))
            {
                double divAnswer=(Double) arr.get(i-1)/(Double) arr.get(i+1);

                arr.set(i-1,divAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("+"))
            {
                double plusAnswer=(Double) arr.get(i-1)+(Double) arr.get(i+1);

                arr.set(i-1,plusAnswer);
                arr.remove(arr.get(i));
                arr.remove(arr.get(i));

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("-"))
            {
                double minessAnswer=(Double) arr.get(i-1)-(Double)arr.get(i+1);

                arr.set(i-1,minessAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        return (Double) arr.get(0);
    }

    private double doCalculate(List inputedArr)
    {
        List arr=inputedArr;

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("|"))
            {
                double abs=(Double) arr.get(i+1);

                if ((Double)arr.get(i+1)<0)
                {
                    abs=(Double) arr.get(i+1)*(-1);

                }

                arr.set(i,abs);
                arr.remove(i+1);

                i-=1;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("^"))
            {
                double powerAnswer=Math.pow((Double) arr.get(i-1),(Double) arr.get(i+1));

                arr.set(i-1,powerAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("×"))
            {
                double mulAnswer=(Double) arr.get(i-1)*(Double)arr.get(i+1);

                arr.set(i-1,mulAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("/"))
            {
                double divAnswer=(Double) arr.get(i-1)/(Double) arr.get(i+1);

                arr.set(i-1,divAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("+"))
            {
                double plusAnswer=(Double) arr.get(i-1)+(Double) arr.get(i+1);

                arr.set(i-1,plusAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }

        for (int i=0;i<arr.size();i++)
        {
            if (arr.get(i).equals("-"))
            {
                double minessAnswer=(Double) arr.get(i-1)-(Double)arr.get(i+1);

                arr.set(i-1,minessAnswer);
                arr.remove(i);
                arr.remove(i);

                i-=2;
            }
        }


        return (Double) arr.get(0);
    }

    //this method give index of last "(" and first ")" after last index Of open
    private int[] index_parantez(ArrayList arrayList)
    {
        int lastOpen=-1;
        int firstClose=-1;


        for (int i=0;i<arrayList.size();i++)
        {
            if (arrayList.get(i).equals("("))
            {
                lastOpen=i;
            }
        }

        int i=-1;
        if (lastOpen!=-1)
        {
            i=lastOpen;
            boolean flag=true;

            while (i<arrayList.size() && flag)
            {
                if (arrayList.get(i).equals(")") )
                {
                    firstClose = i;
                    flag=false;
                }

                i++;
            }
        }


        if (lastOpen!=-1 && firstClose == -1)
        {
            arrayList.add(")");
            firstClose=arrayList.size()-1;
        }

        int[] result={lastOpen,firstClose};
        return result;
    }

    private int doubleToInteger(double number)
    {
        String stringNumber=number+"";
        int i=0;

        String result="";

        while (stringNumber.charAt(i)!='.')
        {
            result+=stringNumber.charAt(i);
            i++;
        }

        return Integer.parseInt(result);
    }



}
