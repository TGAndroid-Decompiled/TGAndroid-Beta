package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class z79 extends FrameLayout {
    public final lc0 a;
    public final TextView b;
    public u79 c;

    public z79(int i, kqb kqbVar, Context context) {
        super(context);
        this.a = new lc0(i, this, gl.M(24.0f), gl.M(10.0f), gl.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        nrb.X(textView, pqb.E8, kqbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(gl.M(16.0f), 0, gl.M(68.0f), 0);
        addView(textView, que.g());
    }

    public final hcc a(e eVar, long j, int i, byte[] bArr, int i2, gfc gfcVar) {
        u79 u79Var = this.c;
        if (u79Var != null) {
            return u79Var;
        }
        y79 y79Var = new y79(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new om8(this, (byte) 27), gfcVar);
        gl.e3(new om8(y79Var, (byte) 28), 1000L);
        u79 u79Var2 = new u79(eVar, new t79(y79Var, (byte) 0), i2);
        this.c = u79Var2;
        u79Var2.g3.r = false;
        u79Var2.j(new dj1(this, y79Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - gl.M(11.0f);
        lc0 lc0Var = this.a;
        lc0Var.setBounds(width - ((int) lc0Var.c.d.f.a), gl.M(12.0f), getWidth() - gl.M(11.0f), gl.M(24.0f) + gl.M(12.0f));
        lc0Var.c(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    public void setText(String str) {
        this.b.setText(str);
    }
}
