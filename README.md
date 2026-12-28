# မွန်စာ — Android starter project

## ပါဝင်သည့်အရာ
- Jetpack Compose ဖြင့် ခေတ်မီ၊ ရိုးရှင်းသော UI
- ပင်မစာမျက်နှာနှင့် အောက်ခြေ navigation
- စာရေးမျက်နှာ၊ မှတ်စုမျက်နှာ (လက်ရှိ run အတွင်း ယာယီမှတ်ဉာဏ်)
- ဖောင့်မျှဝေခြင်းနှင့် မွန်ပြက္ခဒိန်အတွက် အစမ်းမျက်နှာ
- ကိုယ်ရေးအချက်အလက် မျက်နှာ

## Android Studio ဖြင့် ဖွင့်ရန်
1. Android Studio ကိုဖွင့်ပါ။
2. `Open` ကိုရွေးပြီး ဒီ project folder ကိုဖွင့်ပါ။
3. Gradle sync ပြီးသည်အထိ စောင့်ပါ။
4. Android ဖုန်း သို့မဟုတ် emulator ကိုချိတ်ပြီး Run ကိုနှိပ်ပါ။

## အရေးကြီးသော မှတ်ချက်
ဤသည်မှာ UI starter / prototype ဖြစ်ပြီး production-ready app မဟုတ်သေးပါ။
- မှတ်စုများကို လက်ရှိ run အတွင်းသာ မှတ်ထားသည်။ Room database ဖြင့် အမြဲတမ်းသိမ်းဆည်းမှုကို နောက်အဆင့်တွင် ထည့်ရန်လိုသည်။
- ဖောင့် upload/share အတွက် file picker နှင့် sharing backend မချိတ်ဆက်ရသေးပါ။
- မွန်ပြက္ခဒိန်တွက်ချက်မှုနှင့် ပွဲတော်ဒေတာ မထည့်ရသေးပါ။ မှားယွင်းသောရက်စွဲ မပြရန် placeholder ထားထားသည်။
- Noto Sans Myanmar နှင့် မွန်စာ glyph များကို စစ်ဆေးထားသော font asset များ ထည့်ရန်လိုသည်။ `app/src/main/res/font/` ထဲသို့ လိုင်စင်ခွင့်ပြုသော `.ttf`/`.otf` ဖိုင်များထည့်ပြီး Compose Typography တွင် ချိတ်ဆက်ပါ။

## GitHub Actions ဖြင့် APK ထုတ်ရန် (ဖုန်းမှလည်း လုပ်နိုင်)
1. GitHub အကောင့်ဝင်ပြီး repository အသစ်တစ်ခု ဖန်တီးပါ။
2. ဒီ project ထဲက ဖိုင်အားလုံးကို repository ထဲ upload လုပ်ပါ (hidden `.github` folder ပါဝင်စေရန်)။
3. Repository ရှိ `Actions` tab ကိုဖွင့်ပါ။ `Build Mon Sa APK` workflow ကိုရွေးပြီး `Run workflow` ကိုနှိပ်ပါ။
4. Build အောင်မြင်လျှင် run အောက်ခြေရှိ `Artifacts` မှ `monsa-debug-apk` ကို download လုပ်ပါ။
5. ZIP ကိုဖြည်ပြီး `app-debug.apk` ကို Android ဖုန်းတွင်ဖွင့်ကာ install လုပ်ပါ။ Android က မေးလာလျှင် ဒီ browser/file manager မှ install ခွင့်ပြုပါ။

မှတ်ချက်: GitHub account လိုအပ်သည်။ ပထမဆုံး build တွင် dependency download လုပ်သဖြင့် အချိန်ယူနိုင်သည်။ ဒီ workflow သည် debug APK ထုတ်ပေးသည်။
