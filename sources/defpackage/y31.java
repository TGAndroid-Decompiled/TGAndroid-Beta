package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PremiumPreviewFragment;
public final class y31 extends ClickableSpan {
    public final byte a;
    public final Object b;

    public y31(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                uf1 uf1Var = (uf1) obj;
                Context context = uf1Var.getContext();
                k11.u(context, "https://fragment.com/username/" + ((vf1) uf1Var.N).e.r);
                return;
            case 2:
                ((xg1) obj).finishFragment();
                return;
            case 3:
                ((rv0) obj).run();
                return;
            case 4:
                p52 p52Var = (p52) obj;
                ywc.O0(p52Var.J, p52Var.c, p52Var.getContext());
                return;
            case 5:
                qd5 qd5Var = (qd5) obj;
                nd5 nd5Var = qd5Var.J;
                if (nd5Var != null && (groupCallMessage = qd5Var.I) != null) {
                    ((hb5) nd5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                j86 j86Var = ((b86) obj).c;
                ao0.y0(j86Var.n1, j86Var.H0, j86Var.R1, null);
                return;
            case 8:
                ((ek6) obj).p(false);
                return;
            case 9:
                return;
            case 10:
                ((ehb) obj).S1.T();
                return;
            case 11:
                k0d k0dVar = (k0d) obj;
                ywc.O0(k0d.e0(k0dVar), k0dVar.getResourceProvider(), k0dVar.getParentActivity());
                return;
            default:
                z0d z0dVar = (z0d) obj;
                ywc.O0(z0d.d0(z0dVar), z0dVar.getResourceProvider(), z0dVar.getParentActivity());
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
                textPaint.setColor(xtb.v0(xtb.Fi, ((p52) obj).c));
                textPaint.setUnderlineText(false);
                return;
            case 5:
                return;
            case 6:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 7:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                int i = xtb.Xc;
                j86 j86Var = ((b86) obj).c;
                int i2 = j86.N2;
                textPaint.setColor(xtb.v0(i, j86Var.H0));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((qq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
            case 11:
                textPaint.setColor(((k0d) obj).getThemedColor(xtb.Fi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((z0d) obj).getThemedColor(xtb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
