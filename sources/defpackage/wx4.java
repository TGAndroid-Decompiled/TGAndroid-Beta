package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class wx4 extends FrameLayout implements fg4, w6c {
    public ShapeDrawable a;
    public final z6c b;
    public final nlb c;
    public final TextView d;
    public final ep0 e;

    public wx4(Context context, z6c z6cVar) {
        super(context);
        this.e = new ep0(0, this, k93.h, 380L, false);
        this.b = z6cVar;
        nlb nlbVar = new nlb(z6cVar, context, false);
        this.c = nlbVar;
        addView(nlbVar, eff.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, eff.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = d7c.Z(cn.M(10.0f), mr2.p(d7c.u0(d7c.Fl, this.b), 25));
        }
        ep0 ep0Var = this.e;
        if (ep0Var.f == z && !z2) {
            return;
        }
        ep0Var.a(z, z2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.Fl));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            ep0 ep0Var = this.e;
            if (ep0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                wx3.b(canvas, this.a, cn.V1(0.9f, 1.0f, ep0Var.e));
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
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        z6c z6cVar = this.b;
        if (shapeDrawable != null) {
            d7c.B1(mr2.p(d7c.u0(d7c.Fl, z6cVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(mr2.p(d7c.u0(d7c.Fl, z6cVar), 229));
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    @Override
    public final void u0(float f, int i) {
    }
}
