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
    public final dra a;
    public final rua b;
    public final dra c;
    public final ysb d;
    public boolean e;
    public TL_account.TL_businessChatLink f;

    public x41(Context context, ysb ysbVar) {
        super(context);
        int i;
        int i2;
        this.d = ysbVar;
        setWillNotDraw(false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131232208);
        imageView.setPadding(gl.M(9.0f), gl.M(9.0f), gl.M(9.0f), gl.M(9.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = gl.M(36.0f);
        int i3 = ctb.Fi;
        ShapeDrawable K = ctb.K(M, ctb.w0(null, i3, false));
        wtb M2 = aub.M(i3);
        imageView.setBackground(K);
        aub.j(imageView, K, M2, null, null);
        imageView.setOnClickListener(new k1(this, (byte) 26));
        addView(imageView, uxe.i(36.0f, 36.0f, 8388627, 14.0f, 0.0f, 14.0f, 0.0f));
        dra draVar = new dra(context);
        this.a = draVar;
        draVar.setTextSize(15);
        aub.W(draVar, ctb.G6, null);
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        draVar.setGravity(i);
        addView(draVar, uxe.i(-1.0f, 20.0f, 55, 64.0f, 10.0f, 14.0f, 0.0f));
        dra draVar2 = new dra(context);
        this.c = draVar2;
        draVar2.setTextSize(14);
        int i4 = ctb.z6;
        aub.W(draVar2, i4, null);
        if (ve6.a0) {
            i2 = 3;
        } else {
            i2 = 5;
        }
        draVar2.setGravity(i2);
        addView(draVar2, uxe.i(-1.0f, 18.0f, 55, 64.0f, 10.66f, 14.0f, 0.0f));
        rua ruaVar = new rua(context);
        this.b = ruaVar;
        ruaVar.setTextSize(1, 13.0f);
        ruaVar.setMaxLines(1);
        ruaVar.setEllipsize(TextUtils.TruncateAt.END);
        aub.X(ruaVar, i4, ysbVar);
        ruaVar.setGravity(ve6.a0 ? 5 : 3);
        ruaVar.r = false;
        ruaVar.setUseAlphaForEmoji(false);
        nr7.i(ruaVar);
        addView(ruaVar, uxe.i(-1.0f, 20.0f, 87, 64.0f, 0.0f, 14.0f, 6.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = ctb.U0("paintDivider", this.d);
            if (U0 == null) {
                U0 = ctb.j0;
            }
            Paint paint = U0;
            float f2 = 64.0f;
            if (ve6.a0) {
                f = 0.0f;
            } else {
                f = 64.0f;
            }
            float M = gl.M(f);
            float measuredHeight = getMeasuredHeight() - 1;
            int width = getWidth();
            if (!ve6.a0) {
                f2 = 0.0f;
            }
            canvas.drawRect(M, measuredHeight, width - gl.M(f2), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = ve6.a0;
        dra draVar = this.c;
        dra draVar2 = this.a;
        if (z2) {
            draVar2.setPadding(draVar.getTextWidth(), 0, 0, 0);
        } else {
            draVar2.setPadding(0, 0, draVar.getTextWidth(), 0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(56.0f) + (this.e ? 1 : 0), 1073741824));
    }
}
