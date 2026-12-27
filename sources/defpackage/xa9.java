package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class xa9 extends xoe {
    public final int a;
    public final krd b;
    public final uya c;

    public xa9(uya uyaVar, int i, krd krdVar) {
        this.c = uyaVar;
        this.a = i;
        this.b = krdVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        uya uyaVar = this.c;
        igb igbVar = uyaVar.e;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            if (intValue != -1 && intValue != -2) {
                arrayList2.add(num);
            }
        }
        igbVar.l(arrayList2);
        kb9 currentPage = uyaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = igbVar.f(currentPage.e.d) + 1;
            }
            uyaVar.n.g(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        jgb jgbVar;
        boolean z;
        kb9 kb9Var = (kb9) view;
        uya uyaVar = this.c;
        igb igbVar = uyaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            jgbVar = uyaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < igbVar.d().size()) {
                    jgbVar = igbVar.e(((TL_stars.TL_starGiftCollection) igbVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                igbVar.getClass();
            }
            jgbVar = null;
            z = true;
        }
        kb9Var.d = z;
        kb9Var.e = jgbVar;
        if (jgbVar != null) {
            jgbVar.a();
        }
        kb9Var.g(false);
        LinearLayout linearLayout = kb9Var.H;
        if (linearLayout != null) {
            if (!kb9Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        kb9Var.setVisibleHeight(uyaVar.c0);
        kb9Var.setHasTabs(!igbVar.d().isEmpty());
    }

    @Override
    public final boolean c(int i) {
        if (i == 0) {
            return false;
        }
        return true;
    }

    @Override
    public final View d(int i) {
        if (i == -1) {
            return null;
        }
        int i2 = this.a;
        krd krdVar = this.b;
        uya uyaVar = this.c;
        kb9 kb9Var = new kb9(uyaVar, i2, krdVar);
        ea5 ea5Var = uyaVar.S;
        if (ea5Var != null) {
            ea5Var.b(kb9Var.f);
        }
        return kb9Var;
    }

    @Override
    public final int e() {
        return this.c.e.d().size() + 1;
    }

    @Override
    public final int f(int i) {
        if (i == 0) {
            return -2;
        }
        return ((TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1)).collection_id;
    }

    @Override
    public final CharSequence g(int i) {
        if (i == 0) {
            return qo6.M0(2131750126, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(an.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new ao(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
            spannableStringBuilder.insert(0, (CharSequence) spannableStringBuilder2);
        }
        return spannableStringBuilder;
    }

    @Override
    public final int h(int i) {
        if (i == 0) {
            return 0;
        }
        return 1;
    }
}
