package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.HashSet;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class z31 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public z31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        e97 e97Var;
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                uf1 uf1Var = (uf1) obj;
                Context context = uf1Var.getContext();
                l11.u(context, "https://fragment.com/username/" + ((vf1) uf1Var.N).e.r);
                return;
            case 2:
                ((xg1) obj).finishFragment();
                return;
            case 3:
                ((sv0) obj).run();
                return;
            case 4:
                p52 p52Var = (p52) obj;
                pyc.O0(p52Var.J, p52Var.c, p52Var.getContext());
                return;
            case 5:
                ic4 ic4Var = (ic4) obj;
                ec4 ec4Var = ic4Var.P;
                if (ec4Var != null && (e97Var = ic4Var.Q) != null) {
                    gr7 gr7Var = (gr7) ec4Var;
                    if (gr7Var.n3 == 0) {
                        ts7 ts7Var = gr7Var.E3.o0;
                        TLRPC.Message message = e97Var.k;
                        ts7Var.getClass();
                        String g = ts7.g(message);
                        HashSet hashSet = ts7Var.h;
                        if (!hashSet.remove(g)) {
                            hashSet.add(g);
                        }
                        ts7Var.b.a(message);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                zd5 zd5Var = (zd5) obj;
                wd5 wd5Var = zd5Var.J;
                if (wd5Var != null && (groupCallMessage = zd5Var.I) != null) {
                    ((qb5) wd5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 7:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 8:
                u86 u86Var = ((m86) obj).c;
                bo0.y0(u86Var.n1, u86Var.H0, u86Var.R1, null);
                return;
            case 9:
                ((pk6) obj).p(false);
                return;
            case 10:
                return;
            case 11:
                ((rib) obj).S1.T();
                return;
            case 12:
                x1d x1dVar = (x1d) obj;
                pyc.O0(x1d.e0(x1dVar), x1dVar.getResourceProvider(), x1dVar.getParentActivity());
                return;
            default:
                n2d n2dVar = (n2d) obj;
                pyc.O0(n2d.d0(n2dVar), n2dVar.getResourceProvider(), n2dVar.getParentActivity());
                return;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 2:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 3:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 4:
                textPaint.setColor(lvb.v0(lvb.Fi, ((p52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                textPaint.setColor(lvb.v0(lvb.J6, ((ic4) obj).b));
                textPaint.setUnderlineText(false);
                return;
            case 6:
                return;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = lvb.Xc;
                u86 u86Var = ((m86) obj).c;
                int i2 = u86.N2;
                textPaint.setColor(lvb.v0(i, u86Var.H0));
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 10:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((zr8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 11:
                textPaint.setUnderlineText(false);
                return;
            case 12:
                textPaint.setColor(((x1d) obj).getThemedColor(lvb.Fi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((n2d) obj).getThemedColor(lvb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
