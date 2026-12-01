package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.tgnet.tl.TL_account;
public final class x41 extends FrameLayout {
    public final ara a;
    public final oua b;
    public final ara c;
    public final vsb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public x41(Context context, vsb vsbVar) {
        super(context);
        int i;
        int i2;
        this.d = vsbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(36.0f);
        int i3 = zsb.Fi;
        ShapeDrawable K = zsb.K(M, zsb.w0(null, i3, false));
        ttb M2 = xtb.M(i3);
        imageView.setBackground(K);
        xtb.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, rxe.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        ara araVar = new ara(context);
        this.a = araVar;
        araVar.setTextSize(15);
        xtb.W(araVar, zsb.G6, null);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        araVar.setGravity(i);
        addView(araVar, rxe.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        ara araVar2 = new ara(context);
        this.c = araVar2;
        araVar2.setTextSize(14);
        int i4 = zsb.z6;
        xtb.W(araVar2, i4, null);
        if (ue6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        araVar2.setGravity(i2);
        addView(araVar2, rxe.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        oua ouaVar = new oua(context);
        this.b = ouaVar;
        ouaVar.setTextSize(1, 13.0f);
        ouaVar.setMaxLines(1);
        ouaVar.setEllipsize(TextUtils.TruncateAt.END);
        xtb.X(ouaVar, i4, vsbVar);
        ouaVar.setGravity(ue6.a0 ? 5 : 3);
        ouaVar.r = false;
        ouaVar.setUseAlphaForEmoji(false);
        kr7.i(ouaVar);
        addView(ouaVar, rxe.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = zsb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = zsb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (ue6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ue6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - gl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ue6.a0;
        ara araVar = this.c;
        ara araVar2 = this.a;
        if (z2) {
            araVar2.setPadding(araVar.getTextWidth(), 0, 0, 0);
        } else {
            araVar2.setPadding(0, 0, araVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
