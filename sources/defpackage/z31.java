package defpackage;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.messenger.voip.GroupCallMessage;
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
        GroupCallMessage groupCallMessage;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c41) obj).a.presentFragment(new PremiumPreviewFragment(0, "settings"));
                return;
            case 1:
                vf1 vf1Var = (vf1) obj;
                Context context = vf1Var.getContext();
                l11.u(context, "https://fragment.com/username/" + ((wf1) vf1Var.N).e.r);
                return;
            case 2:
                ((yg1) obj).finishFragment();
                return;
            case 3:
                ((sv0) obj).run();
                return;
            case 4:
                q52 q52Var = (q52) obj;
                ywc.O0(q52Var.J, q52Var.c, q52Var.getContext());
                return;
            case 5:
                rd5 rd5Var = (rd5) obj;
                od5 od5Var = rd5Var.J;
                if (od5Var != null && (groupCallMessage = rd5Var.I) != null) {
                    ((ib5) od5Var).a(groupCallMessage);
                    return;
                }
                return;
            case 6:
                ((ActionBarLayout) ((LaunchActivity) obj).N()).S(new PremiumPreviewFragment(0, "gift"));
                return;
            case 7:
                k86 k86Var = ((c86) obj).c;
                bo0.y0(k86Var.n1, k86Var.H0, k86Var.R1, null);
                return;
            case 8:
                ((fk6) obj).p(false);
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
                textPaint.setColor(wtb.v0(wtb.Fi, ((q52) obj).c));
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
                k86 k86Var = ((c86) obj).c;
                int i2 = k86.N2;
                textPaint.setColor(wtb.v0(i, k86Var.H0));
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
                textPaint.setColor(((k0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                return;
            default:
                textPaint.setColor(((z0d) obj).getThemedColor(wtb.Fi));
                textPaint.setUnderlineText(false);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(TextPaint textPaint) {
    }
}
