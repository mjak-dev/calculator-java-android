package com.example.calculator;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.bernilo.apprequirenment.InAppUpdateHandler;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAd;
import com.google.android.gms.ads.rewardedinterstitial.RewardedInterstitialAdLoadCallback;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private final String TAG_MAIN_ACTIVITY = "MainActivity";

    private TextView   calculateTypes;
    private TextView   result;

    //to showing advertise
    private AdRequest adRequest;

    private ArrayList line=new ArrayList();

    private Calculating calculating=new Calculating();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        try
        {
            //initialize views and variables
            init();

            //setup onClick for calculator buttons
            keyboardOnclicks();

            //checking and install inAppUpdate
            InAppUpdateHandler.getInstance(this).inAppUpdate();

//            //initialize Facebook Audience Network for showing advertise
//            FacebookAudienceNetworkHandler.initAdvertise(this);

            //show user an advertise
            loadRewardInterstitial();

        }
        catch (Exception e)
        {
            setContentView(R.layout.activity_main);

            calculateTypes.setText("محاسبه با خطا روبه رو شده است");
        }

    }

    private void loadInterstitialAd() {
        InterstitialAd.load(getApplicationContext(), getString(R.string.interstitial_adUnit),
                adRequest, new InterstitialAdLoadCallback() {
            @Override
            public void onAdLoaded(@NonNull InterstitialAd interstitialAd) {
                super.onAdLoaded(interstitialAd);
                interstitialAd.show(MainActivity.this);
            }
        });
    }
    private void loadReward() {

        RewardedAd.load(this, getString(R.string.rewarded_adUnit),
                adRequest, new RewardedAdLoadCallback() {
                    @Override
                    public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                        super.onAdFailedToLoad(loadAdError);
                        Log.d(TAG_MAIN_ACTIVITY, "onAdFailedToLoad: ");
                    }

                    @Override
                    public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                        super.onAdLoaded(rewardedAd);
                        rewardedAd.show(MainActivity.this, rewardItem -> {
                            if (rewardItem.getAmount() <10)
                                loadReward();
                        });
                    }
                });
    }
    private void loadRewardInterstitial() {
        RewardedInterstitialAd.load(MainActivity.this, getString(R.string.rewardInterstitial_adUnit),
                adRequest, new RewardedInterstitialAdLoadCallback() {
                    @Override
                    public void onAdLoaded(@NonNull RewardedInterstitialAd rewardedInterstitialAd) {
                        super.onAdLoaded(rewardedInterstitialAd);
                        rewardedInterstitialAd.show(MainActivity.this, rewardItem -> {
                            if (rewardItem.getAmount() <10 )
                                loadRewardInterstitial();
                        });
                    }
                });
    }

    private void init()
    {
        calculateTypes =findViewById(R.id.tv_show_calculates);
        result         =findViewById(R.id.tv_show_result);
        adRequest = new AdRequest.Builder().build();
    }

    private void keyboardOnclicks()
    {
        Button but0=findViewById(R.id.type_0);
        Button but1=findViewById(R.id.type_1);
        Button but2=findViewById(R.id.type_2);
        Button but3=findViewById(R.id.type_3);
        Button but4=findViewById(R.id.type_4);
        Button but5=findViewById(R.id.type_5);
        Button but6=findViewById(R.id.type_6);
        Button but7=findViewById(R.id.type_7);
        Button but8=findViewById(R.id.type_8);
        Button but9=findViewById(R.id.type_9);

        but0.setOnClickListener(new OnClick());
        but1.setOnClickListener(new OnClick());
        but2.setOnClickListener(new OnClick());
        but3.setOnClickListener(new OnClick());
        but4.setOnClickListener(new OnClick());
        but5.setOnClickListener(new OnClick());
        but6.setOnClickListener(new OnClick());
        but7.setOnClickListener(new OnClick());
        but8.setOnClickListener(new OnClick());
        but9.setOnClickListener(new OnClick());

    }

    public void deleteClick(View button)
    {
        String tvValue=calculateTypes.getText().toString();

        if (line.size()==0 && tvValue.length()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (tvValue.charAt(tvValue.length()-1)=='a' || tvValue.charAt(tvValue.length()-1)=='b' || tvValue.charAt(tvValue.length()-1)=='c'
                || tvValue.charAt(tvValue.length()-1)=='.')
        {
            String tv_text="";

            for (int j=0;j<tvValue.length()-1;j++)
            {
                tv_text+=tvValue.charAt(j);
            }

            calculateTypes.setText(tv_text);

            return;
        }

        if (line.size()==0 && calculateTypes.getText().toString().length()!=0)
        {
            String tvValueType=calculateTypes.getText().toString();
            String tvText="";

            for (int i=0;i<tvValueType.length();i++)
            {
                tvText+=tvValueType.charAt(i)+"";
            }

            calculateTypes.setText(tvText);
            return;

        }

        String deleted = "";

        for (int i = 0; i < tvValue.length() - 1; i++)
        {
                deleted += tvValue.charAt(i) + "";
        }

        calculateTypes.setText(deleted);

        if (isNumber(line.get(line.size() - 1) + "") == true && !line.get(line.size()-1).equals("-"))
        {
            // if last number in line be between 0 and -10
            if ((Double) line.get(line.size() - 1) < 0 && ((Double) line.get(line.size() - 1) > (-10)))
            {
                String tvtype = calculateTypes.getText().toString();

                String calculate_type = "";
                for (int i = 0; i < line.size() - 1; i++) {
                    calculate_type += tvtype.charAt(i);
                }
                calculateTypes.setText(calculate_type);
            }


            double number = 0;

            //if last index in line be Integer
            if (((Double)line.get(line.size() - 1)).intValue() == (Double) line.get(line.size() - 1))
            {
                number = ((Double) line.get(line.size() - 1)).intValue() / 10;
            }
            //if last index in line be decimal
            else
            {
                String numberString = line.get(line.size() - 1) + "";

                String resultNumber = "";

                for (int i = 0; i < numberString.length() - 1; i++) {
                    resultNumber += numberString.charAt(i) + "";
                }

                number = Double.parseDouble(resultNumber);
            }

            line.set(line.size() - 1, number);

            //checking for resultValue
            if (isNumber(line.get(line.size()-1)+"")==true && !line.get(line.size()-1).equals("-"))
            {
                //result Value
                if ((Double) calculating.result(copyLine()) == ((Double) calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double) calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }

            }

            if (line.get(line.size() - 1).equals(0.0))
            {
                    line.remove(line.get(line.size() - 1));
            }

            return;
        }
        else
        {
            line.remove(line.size() - 1);

            //result Value
            if (isNumber(line.get(line.size()-1)+"")==true && !line.get(line.size()-1).equals("-") &&
                    calculating.result(copyLine()) == ((Double)calculating.result(copyLine())).intValue()) {

                result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
            }
            else if (isNumber(line.get(line.size()-1)+"")==false)
            {
                return;
            }
            else
            {
                result.setText(separator(calculating.result(copyLine()) + ""));
            }

            return;
        }


    }

    public void clearAllClick(View Button)
    {
        line.removeAll(line);
        calculateTypes.setText(null);
        result.setText(null);
    }

    public void positiveAndNegative_Click(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "فرمت وارد شده اشتباه میباشد", Toast.LENGTH_SHORT).show();
            return;
        }


        if (!line.get(line.size()-1).equals(")") && !line.get(line.size()-1).equals("-") && (Double)line.get(line.size()-1)>0)
        {
            delete_lastIndex_show();

            double number=(Double)line.get(line.size()-1)*(-1);

            line.set(line.size()-1,"(");
            line.add(number);
            line.add(")");

            if (number==(int)number)
            {
                calculateTypes.setText(calculateTypes.getText().toString()+"("+(int)(number)+")");

                //result for tv in show
                if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }
                return;
            }
            else
            {
                calculateTypes.setText(calculateTypes.getText().toString()+"("+number+")");

                //result Value
                if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }
                return;
            }
        }
        else
        {
            double number=(Double)line.get(line.size()-2)*(-1);

            line.set(line.size()-1,number);
            line.remove(line.size()-2);
            line.remove(line.size()-2);


            String tvType=calculateTypes.getText().toString();
            String tvText="";

            for (int i=0;i<tvType.length()-1;i++)
            {
                tvText+=tvType.charAt(i)+"";
            }

            calculateTypes.setText(tvText);
            delete_lastIndex_show();

            tvType=calculateTypes.getText().toString();
            tvText="";

            for (int i=0;i<tvType.length()-2;i++)
            {
                tvText+=tvType.charAt(i)+"";
            }

            if (number==(int)number)
            {
                calculateTypes.setText(tvText+(int)number+"");

                if (number==(int)number)
                {
                    //result for tv in show
                    if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                    {
                        result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                    }
                    else
                    {
                        result.setText(separator(calculating.result(copyLine()) + ""));
                    }
                    return;
                }
                else
                {
                    //result for tv in show
                    if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                    {
                        result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                    }
                    else
                    {
                        result.setText(separator(calculating.result(copyLine()) + ""));
                    }

                    return;
                }

            }
            else
            {
                calculateTypes.setText(tvText+number);

                if (number==(int)number)
                {
                    calculateTypes.setText(calculateTypes.getText().toString()+"("+(int)number+")");

                    //result for tv in show
                    if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                    {
                        result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                    }
                    else
                    {
                        result.setText(separator(calculating.result(copyLine()) + ""));
                    }
                    return;
                }
                else
                {
                    calculateTypes.setText(calculateTypes.getText().toString()+"("+number+")");

                    if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                    {
                        result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                    }
                    else
                    {
                        result.setText(separator(calculating.result(copyLine()) + ""));
                    }

                    return;
                }

            }
        }

    }

    public void absClick(View button)
    {
        if (line.size()==0)
        {
            line.add("|");
            line.add("(");

            calculateTypes.setText("abs(");
            return;
        }

        int lastIndex=line.size()-1;

        if (isNumber(line.get(lastIndex)+"")==true && !line.get(line.size()-1).equals("-"))
        {
            line.add("×");
            line.add("|");
            line.add("(");

            calculateTypes.setText(calculateTypes.getText().toString()+"× abs(");
            return;
        }
        else
        {
            line.add("|");
            line.add("(");

            calculateTypes.setText(calculateTypes.getText().toString()+"abs(");
            return;
        }

    }

    public void parantezClick(View button)
    {

        int[] openAndClose=openParantez();


        int lastIndex=line.size()-1;

        if (line.size()==0)
        {
            line.add("(");

            calculateTypes.setText(calculateTypes.getText().toString()+"(");

            return;
        }

        if (line.get(lastIndex).equals("(") )
        {
            if (lastIndex-1>=0 && line.get(lastIndex-1).equals("("))
            {
                Toast.makeText(this, "چند پرانتز نمیتواند پشت سر هم باشد", Toast.LENGTH_SHORT).show();
                return;
            }

        }
        else if (openAndClose[0]>openAndClose[1] && isNumber(line.get(lastIndex)+"")==true)
        {
            line.add(")");
            calculateTypes.setText(calculateTypes.getText().toString()+")");

            return;
        }
        else if (isNumber(line.get(lastIndex)+"")==true)
        {
            line.add("×");
            line.add("(");

            calculateTypes.setText(calculateTypes.getText().toString()+"×(");
            return;
        }
        else if (line.get(lastIndex).equals(")"))
        {
            line.add("×");
            line.add("(");

            calculateTypes.setText(calculateTypes.getText().toString()+"×(");

            return;
        }
        else if (isNumber(line.get(lastIndex)+"")==false)
        {
             line.add("(");
             calculateTypes.setText(calculateTypes.getText().toString()+"(");

             return;
        }


        line.add("(");

        calculateTypes.setText(calculateTypes.getText().toString()+"(");

    }

    public void darsadClick(View buttton)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        int lastIndex=line.size()-1;

        if (isNumber(line.get(lastIndex)+"")==false || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "لطفا ابتدا عدد مورد نظر خود را وارد کنید", Toast.LENGTH_SHORT).show();
            return;
        }

        double number=(Double) line.get(lastIndex);
        number*=0.01;

        line.set(line.size()-1,number);


        delete_lastIndex_show();
        calculateTypes.setText(calculateTypes.getText().toString()+(number+""));

        //result Value
        if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
        {
            result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
        }
        else
        {
            result.setText(separator(calculating.result(copyLine()) + ""));
        }

    }

    public void powerClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        int lastIndex=line.size()-1;

        if (isNumber(line.get(lastIndex)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "برای بدست آوردن توان عدد را به توان برسانید", Toast.LENGTH_LONG).show();
            return;
        }

        line.add("^");
        line.add("(");

        calculateTypes.setText(calculateTypes.getText().toString()+"^(");

    }

    public void factoryellClick(View button)
    {

        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (line.get(line.size()-1).equals("."))
        {
            Toast.makeText(this, "لطفا مقدار عددی بعد از ممیز را وارد کنید", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "برای محاسبه فاکتوریل ابتدا ععد را وارد کنید", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false)
        {
            Toast.makeText(this, "لطفا ابتدا عدد مورد نظر خود را برای محاسبه فاکتوریل بدست آورید", Toast.LENGTH_SHORT).show();
            return;
        }


        String fact=calculating.factoryell((Double) line.get(line.size()-1))+"";

        line.set(line.size()-1,Double.parseDouble(fact));

        delete_lastIndex_show();
        calculateTypes.setText(calculateTypes.getText().toString()+fact);


        //result Value
        if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
        {
            result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
        }
        else
        {
            result.setText(separator(calculating.result(copyLine()) + ""));
        }

    }

    public void divClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "فرمت وارد شده اشتباه میباشد", Toast.LENGTH_SHORT).show();
            return;
        }

        line.add("÷");

        calculateTypes.setText(calculateTypes.getText().toString()+"÷");


    }

    public void mulClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "فرمت وارد شده اشتباه میباشد", Toast.LENGTH_SHORT).show();
            return;
        }

        line.add("×");

        calculateTypes.setText(calculateTypes.getText().toString()+"×");
    }

    public void minessClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "فرمت وارد شده اشتباه میباشد", Toast.LENGTH_SHORT).show();
            return;
        }

        line.add("-");

        calculateTypes.setText(calculateTypes.getText().toString()+"-");
    }

    public void plusClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "فرمت وارد شده اشتباه میباشد", Toast.LENGTH_SHORT).show();
            return;
        }

        line.add("+");

        calculateTypes.setText(calculateTypes.getText().toString()+"+");
    }

    public void momayezClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "فرمت وارد شده اشتباه میباشد", Toast.LENGTH_SHORT).show();
            return;
        }

        if (canMomayes()==true)
        {
            calculateTypes.setText(calculateTypes.getText().toString() + ".");
        }
        else
        {
            Toast.makeText(this, "مقدار ورودی اشتباه است لطفا مفدار را به صورت صحیح وارد نمایید", Toast.LENGTH_SHORT).show();
        }
     }

    public void answerClick(View button)
    {
        if (line.size()==0)
        {
            Toast.makeText(this, "هیچ مقداری وارد نشده است ابتدا یک عدد وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        String tvType=calculateTypes.getText().toString();
        result.setText(null);

        if (tvType.charAt(tvType.length()-1)=='.')
        {
            Toast.makeText(this, "لطفا اعدد بعدی خود را وارد کنید ", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isNumber(line.get(line.size()-1)+"")==false && !line.get(line.size()-1).equals(")") || line.get(line.size()-1).equals("-"))
        {
            Toast.makeText(this, "لطفا عدد بعدی را وارد کنید یا یک بار کلید Del را بزنید", Toast.LENGTH_SHORT).show();
            return;
        }

        int[] openAndClose=openParantez();

        if (openAndClose[0]>openAndClose[1])
        {
            int parantezNumber=openAndClose[0]-openAndClose[1];

            for (int i=0;i<parantezNumber;i++)
            {
                line.add(")");
                calculateTypes.setText(calculateTypes.getText().toString()+")");
            }
        }

        double result=calculating.result(line);

        clearAllClick(button);
        line.add(result);

        if (result==((Double)result).intValue())
        {
            calculateTypes.setText(separator(((Double)result).intValue()+""));
            return;
        }
        else
        {
            calculateTypes.setText(separator(result+""));
            return;
        }

    }

    public void adsClick(View button) {
        //play rewardVideo advertise
//        FacebookAudienceNetworkHandler.getInstance(this).playRewardVideo("   ");//todo fill placement
        loadRewardInterstitial();
    }

    private int[] openParantez()
    {
        int open=0;
        int close=0;

        for (int i=0;i<line.size();i++)
        {
            if (line.get(i).equals("("))
            {
                open++;
            }
            if (line.get(i).equals(")"))
            {
                close++;
            }
        }

        int[] result= {open,close};

        return result;
    }

    private boolean isNumber(String input)
    {
        char[] numbers={'0','1','2','3','4','5','6','7','8','9','.','-'};

        char[] inputedChar=input.toCharArray();

        for (int i=0;i<inputedChar.length;i++)
        {
            boolean flag=true;
            int j=0;
            while (flag && j<numbers.length)
            {
                if (inputedChar[i]==numbers[j])
                {
                    flag=false;
                }
                j++;
            }
            if (flag==true)
            {
                return false;
            }
        }
        return true;
    }

    private void delete_lastIndex_show()
    {
        String tvValue=calculateTypes.getText().toString();
        int size=0;

        int j=tvValue.length()-1;
        boolean flag=true;
        while(j>=0 && flag)
        {
            if (isNumber(tvValue.charAt(j)+"")==true && tvValue.charAt(j)!='-')
            {
                size++;
            }
            else
            {
                flag=false;
            }

           j--;
        }

        String tv_text="";

        for (int i=0;i<tvValue.length()-size;i++)
        {
            tv_text+=tvValue.charAt(i)+"";
        }

        calculateTypes.setText(tv_text);
    }

    private class OnClick implements View.OnClickListener
    {
        @Override
        public void onClick(View v)
         {
            if (calculateTypes.getText().toString().length()==0 && v.getId()==R.id.type_0)
            {
                Toast.makeText(MainActivity.this, "0 نمیتواند اولین رقم باشد", Toast.LENGTH_SHORT).show();
                return;
            }

            double typeD=0;
            String typeS="";

            //checking button which used from this OnClickListener
            switch (v.getId())
            {
                case R.id.type_0 :
                    typeD=0;
                    typeS="0";
                    break;

                case R.id.type_1:
                    typeD=1;
                    typeS="1";
                    break;

                case R.id.type_2:
                    typeD=2;
                    typeS="2";
                    break;

                case R.id.type_3:
                    typeD=3;
                    typeS="3";
                    break;

                case R.id.type_4:
                    typeD=4;
                    typeS="4";
                    break;

                case R.id.type_5:
                    typeD=5;
                    typeS="5";
                    break;

                case R.id.type_6:
                    typeD=6;
                    typeS="6";
                    break;

                case R.id.type_7:
                    typeD=7;
                    typeS="7";
                    break;

                case R.id.type_8:
                    typeD=8;
                    typeS="8";
                    break;

                case R.id.type_9:
                    typeD=9;
                    typeS="9";
                    break;
            }


            // if last inputed button from user was "." this number be number*10; number +newButton; number/=10
            if (calculateTypes.getText().toString().length()>1 && calculateTypes.getText().toString().charAt(calculateTypes.getText().toString().length()-1)=='.')
            {
                double number=(Double)line.get(line.size()-1);
                number+=(0.1*typeD);

                line.set(line.size()-1,number);
                calculateTypes.setText(calculateTypes.getText().toString()+typeS);

                 //result for tv in show
                if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }

                return;
            }

            //برای وارد شدن رقم های بعدی ممیز
            if (calculateTypes.getText().toString().length()>=2 && isNumber(line.get(line.size()-1)+"")==true && !line.get(line.size()-1).equals("-") && canMomayes()==false)
            {
                String number = line.get(line.size() - 1) + "";
                number += typeS;

                line.set(line.size() - 1, Double.parseDouble(number));
                calculateTypes.setText(calculateTypes.getText().toString() + typeS);

//                //result for tv in show
                if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }

                return;
            }

            //
            if (line.size()>=1 && isNumber(line.get(line.size()-1)+"")==true && !line.get(line.size()-1).equals("-"))
            {
                double number=(Double)line.get(line.size()-1);
                number *= 10;
                number += typeD;

                line.set(line.size() - 1, number);
                calculateTypes.setText(calculateTypes.getText().toString()+typeS);

//                //result for tv in show
                double answerOfCalculating=calculating.result(copyLine());
                if (answerOfCalculating==((Double)answerOfCalculating).intValue())
                {
                    result.setText(separator(((Double)answerOfCalculating).intValue()+""));
                }
                else
                {
                    result.setText(separator(answerOfCalculating+""));
                }

                return;
            }
            else if (line.size()>=2 && line.get(line.size()-1).equals(")"))
            {
                line.add("×");
                line.add(typeD);

                calculateTypes.setText(calculateTypes.getText().toString()+"×"+typeS);

                //result Value
                if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }
            }
            else
            {
                line.add(typeD);
                calculateTypes.setText(calculateTypes.getText().toString()+typeS);

//                //result for tv in show
                if (calculating.result(copyLine())==((Double)calculating.result(copyLine())).intValue())
                {
                    result.setText(separator(((Double)calculating.result(copyLine())).intValue() + ""));
                }
                else
                {
                    result.setText(separator(calculating.result(copyLine()) + ""));
                }

                return;
            }

         }

    }

    //method for checking  is IntegerNumber or not Number or No
    //hear doesn't used of isNumber method because in isNumber if "-" return true
    private boolean canMomayes()
    {
        String tvType=calculateTypes.getText().toString();
        char numbers[]={'0','1','2','3','4','5','6','7','8','9'};


        String numberToString="";

        int i=tvType.length()-1;
        boolean flag_tvValue=true;
        while (i>=0 && flag_tvValue)
        {
            boolean flag_number=true;
            int j=0;
            while (j<numbers.length && flag_number)
            {
                if (tvType.charAt(i)==numbers[j])
                {
                    flag_number=false;
                    numberToString+=tvType.charAt(i);
                }
                j++;
            }

            if (flag_number==true)
            {
                flag_tvValue=false;
            }

            i--;
        }

        String lastIndexNumber="";
        for (i=numberToString.length()-1;i>=0;i--)
        {
            lastIndexNumber+=numberToString.charAt(i)+"";
        }


        if (tvType.charAt(tvType.length()-1)!='.' &&  Double.parseDouble(lastIndexNumber)==(Double) line.get(line.size()-1))
        {
            return true;
        }
        return false;

    }

    // this method is for copying line ArrayList for resultValue (TextView)
    private ArrayList copyLine()
    {
        ArrayList arrayList=new ArrayList(line.size());

        for (int i=0;i<line.size();i++)
        {
            arrayList.add(line.get(i));
        }

        return arrayList;
    }

    //separator is method for separating number with ","
    //for example 1234 = 1,234
    private String separator(String separator)
    {
        String momayes="";
        String numberToInteger=((Double)Double.parseDouble(separator)).intValue()+"";;

        if (((Double)Double.parseDouble(separator)).intValue()!=Double.parseDouble(separator))
        {
            for (int i=numberToInteger.length();i<separator.length();i++)
            {
                momayes+=separator.charAt(i);
            }
        }


        String changeArrow="";
        for (int i=numberToInteger.length()-1;i>=0;i--)
        {
            changeArrow+=numberToInteger.charAt(i)+"";
        }


        String separated="";
        for (int i=0;i<changeArrow.length();i++)
        {
            separated+=changeArrow.charAt(i);

            if ((i+1)%3==0 && i!=changeArrow.length()-1)
            {
                separated+=",";
            }
        }

        String result="";
        for (int i=separated.length()-1;i>=0;i--)
        {
            result+=separated.charAt(i);
        }

        result+=momayes;

        return result;
    }

}