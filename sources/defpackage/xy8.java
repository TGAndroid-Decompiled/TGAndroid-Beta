package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class xy8 extends ooc {
    public final int a;
    public final stb b;
    public final sla c;

    public xy8(sla slaVar, int i, stb stbVar) {
        this.c = slaVar;
        this.a = i;
        this.b = stbVar;
    }

    @Override
    public final void a(ArrayList arrayList) {
        sla slaVar = this.c;
        s2b s2bVar = slaVar.e;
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
        s2bVar.l(arrayList2);
        lz8 currentPage = slaVar.getCurrentPage();
        if (currentPage != null) {
            if (currentPage.d) {
                i = s2bVar.f(currentPage.e.d) + 1;
            }
            slaVar.n.f(0.0f, i, i);
        }
    }

    @Override
    public final void b(View view, int i, int i2) {
        t2b t2bVar;
        boolean z;
        lz8 lz8Var = (lz8) view;
        sla slaVar = this.c;
        s2b s2bVar = slaVar.e;
        int i3 = 0;
        if (i2 == 0) {
            t2bVar = slaVar.d;
            z = false;
        } else {
            int i4 = i - 1;
            if (i4 >= 0) {
                if (i4 < s2bVar.d().size()) {
                    t2bVar = s2bVar.e(((TL_stars.TL_starGiftCollection) s2bVar.d().get(i4)).collection_id);
                    z = true;
                }
            } else {
                s2bVar.getClass();
            }
            t2bVar = null;
            z = true;
        }
        lz8Var.d = z;
        lz8Var.e = t2bVar;
        if (t2bVar != null) {
            t2bVar.a();
        }
        lz8Var.g(false);
        LinearLayout linearLayout = lz8Var.E;
        if (linearLayout != null) {
            if (!lz8Var.a.e.h()) {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
        }
        lz8Var.setVisibleHeight(slaVar.V);
        lz8Var.setHasTabs(!s2bVar.d().isEmpty());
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
        stb stbVar = this.b;
        sla slaVar = this.c;
        lz8 lz8Var = new lz8(slaVar, i2, stbVar);
        f25 f25Var = slaVar.O;
        if (f25Var != null) {
            f25Var.b(lz8Var.f);
        }
        return lz8Var;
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
            return qf6.M0(2131750199, null);
        }
        TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c.e.d().get(i - 1);
        if (tL_starGiftCollection == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_starGiftCollection.title);
        if (tL_starGiftCollection.icon != null) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pl.M(16.0f));
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("e ");
            spannableStringBuilder2.setSpan(new pm(tL_starGiftCollection.icon, textPaint.getFontMetricsInt()), 0, 1, 33);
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
