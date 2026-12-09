package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class x19 extends erc {
    public final int a;
    public final iwb b;
    public final goa c;

    public x19(goa goaVar, int i, iwb iwbVar) {
        this.c = goaVar;
        this.a = i;
        this.b = iwbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        goa goaVar = this.c;
        i5b i5bVar = goaVar.e;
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
        i5bVar.l(arrayList2);
        k29 currentPage = goaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = i5bVar.f(currentPage.e.d) + 1;
            }
            goaVar.n.f(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        j5b j5bVar;
        boolean z;
        k29 k29Var = (k29) view;
        goa goaVar = this.c;
        i5b i5bVar = goaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            j5bVar = goaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < i5bVar.d().size()) {
                    j5bVar = i5bVar.e(((TL_stars.TL_starGiftCollection) i5bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                i5bVar.getClass();
            }
            j5bVar = null;
            z = true;
        }
        k29Var.d = z;
        k29Var.e = j5bVar;
        if (j5bVar != null) {
            j5bVar.a();
        }
        k29Var.g(false);
        LinearLayout linearLayout = k29Var.E;
        if (linearLayout != null) {
            if (!k29Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        k29Var.setVisibleHeight(goaVar.W);
        k29Var.setHasTabs(!i5bVar.d().isEmpty());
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
        iwb iwbVar = this.b;
        goa goaVar = this.c;
        k29 k29Var = new k29(goaVar, i2, iwbVar);
        y35 y35Var = goaVar.P;
        if (y35Var != null) {
            y35Var.b(k29Var.f);
        }
        return k29Var;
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
            return kh6.M0(2131750200, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(bm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new bn(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
