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
                xwc.O0(p52Var.J, p52Var.c, p52Var.getContext());
                return;
            case 5:
                pd5 pd5Var = (pd5) obj;
                md5 md5Var = pd5Var.J;
                if (md5Var != null && (groupCallMessage = pd5Var.I) != null) {
                    ((gb5) md5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                i86 i86Var = ((a86) obj).c;
                ao0.y0(i86Var.n1, i86Var.H0, i86Var.R1, null);
                return;
            case 8:
                ((dk6) obj).p(false);
                return;
            case 9:
                return;
            case 10:
                ((dhb) obj).S1.T();
                return;
            case 11:
                j0d j0dVar = (j0d) obj;
                xwc.O0(j0d.e0(j0dVar), j0dVar.getResourceProvider(), j0dVar.getParentActivity());
                return;
            default:
                y0d y0dVar = (y0d) obj;
                xwc.O0(y0d.d0(y0dVar), y0dVar.getResourceProvider(), y0dVar.getParentActivity());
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
                textPaint.setColor(wtb.v0(wtb.Fi, ((p52) obj).c));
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
                int i = wtb.Xc;
                i86 i86Var = ((a86) obj).c;
                int i2 = i86.N2;
                textPaint.setColor(wtb.v0(i, i86Var.H0));
                return;
            case 8:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 9:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                Integer num = ((pq8) obj).l2;
                if (num != null) {
                    textPaint.setColor(num.intValue());
                    return;
                }
                return;
            case 10:
                textPaint.setUnderlineText(false);
                return;
            case 11:
                textPaint.setColor(((j0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((y0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
