package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class wd9 extends FrameLayout {
    public final td0 a;
    public final TextView b;
    public rd9 c;

    public wd9(int i, iwb iwbVar, Context context) {
        super(context);
        this.a = new td0(i, this, bm.M(24.0f), bm.M(10.0f), bm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        lxb.X(textView, nwb.E8, iwbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(bm.M(16.0f), 0, bm.M(68.0f), 0);
        addView(textView, k1f.g());
    }

    public final gic a(e eVar, long j, int i, byte[] bArr, int i2, glc glcVar) {
        rd9 rd9Var = this.c;
        if (rd9Var != null) {
            return rd9Var;
        }
        vd9 vd9Var = new vd9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new o39(this, (byte) 10), glcVar);
        bm.g3(new o39(vd9Var, (byte) 11), 1000L);
        rd9 rd9Var2 = new rd9(eVar, new qd9(vd9Var, (byte) 0), i2);
        this.c = rd9Var2;
        rd9Var2.h3.r = false;
        rd9Var2.j(new ok1(this, vd9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - bm.M(11.0f);
        td0 td0Var = this.a;
        td0Var.setBounds(width - ((int) td0Var.c.d.f.a), bm.M(12.0f), getWidth() - bm.M(11.0f), bm.M(24.0f) + bm.M(12.0f));
        td0Var.c(canvas);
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
