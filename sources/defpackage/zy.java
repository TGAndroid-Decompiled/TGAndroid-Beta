package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class zy extends z4b {
    public final fz n0;

    public zy(fz fzVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.n0 = fzVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        fz fzVar = this.n0;
        Context context = fzVar.getContext();
        Activity X = gl.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fzVar.H0, context);
        String M0 = ve6.M0(2131750296, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.a0(null, null, 2131750295, Integer.valueOf(fzVar.c2.d.gifts_per_round));
        bz bzVar = new bz(context, fzVar.H0, m00.e(context, 2131232778));
        bzVar.setTextSize(1, 18.0f);
        aub.X(bzVar, ctb.j5, fzVar.H0);
        aub.l(bzVar, 34, ctb.Oi, fzVar.H0);
        bzVar.setHintText(ve6.M0(2131750294, null));
        bzVar.setFocusable(true);
        bzVar.setInputType(2);
        bzVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        aub.F(bzVar, ctb.k6, ctb.l6, ctb.p7, fzVar.H0);
        bzVar.setImeOptions(268435462);
        bzVar.setBackgroundDrawable(null);
        bzVar.l1 = gl.M(24.0f);
        bzVar.setPadding(gl.M(24.0f), gl.M(6.0f), 0, gl.M(6.0f));
        bzVar.addTextChangedListener(new cz(fzVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(bzVar, uxe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(300.0f);
        alertDialog$Builder.j(ve6.M0(2131750298, null), new o(fzVar, bzVar, (byte) 15));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new ag((byte) 29));
        hd[] hdVarArr = {hdVar};
        if (Q != null) {
            gl.V2(X, Q.getClassGuid());
        }
        hdVarArr[0].setOnDismissListener(new bf(bzVar, Q, X, (byte) 2));
        hdVarArr[0].setOnShowListener(new hg(bzVar, (byte) 1));
        hdVarArr[0].show();
        View c = hdVarArr[0].c(-1);
        viewArr[0] = c;
        c.setAlpha(0.6f);
        hdVarArr[0].k0 = false;
        bzVar.setSelection(bzVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - gl.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void e(int i) {
        this.n0.V0(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.n0.V0(i);
    }
}
