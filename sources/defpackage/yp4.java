package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class yp4 extends FrameLayout implements b94, hqb {
    public ShapeDrawable a;
    public final kqb b;
    public final m5b c;
    public final TextView d;
    public final fm0 e;

    public yp4(Context context, kqb kqbVar) {
        super(context);
        this.e = new fm0(0, this, t43.h, 380L, false);
        this.b = kqbVar;
        m5b m5bVar = new m5b(kqbVar, context, false);
        this.c = m5bVar;
        addView(m5bVar, que.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, que.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = pqb.b0(gl.M(10.0f), en2.o(pqb.v0(pqb.Nl, this.b), 25));
        }
        fm0 fm0Var = this.e;
        if (fm0Var.f == z && !z2) {
            return;
        }
        fm0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Nl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            fm0 fm0Var = this.e;
            if (fm0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                lr3.b(canvas, this.a, gl.S1(0.9f, 1.0f, fm0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        TLRPC.Document document;
        this.d.setText(tL_messages_stickerSet.set.short_name);
        if (!tL_messages_stickerSet.documents.isEmpty()) {
            document = tL_messages_stickerSet.documents.get(0);
        } else {
            document = null;
        }
        this.c.d(document, null, null, null, false, false);
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        kqb kqbVar = this.b;
        if (shapeDrawable != null) {
            pqb.A1(en2.o(pqb.v0(pqb.Nl, kqbVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(en2.o(pqb.v0(pqb.Nl, kqbVar), 229));
    }

    @Override
    public final void v0(float f, int i) {
    }
}
