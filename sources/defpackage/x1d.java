package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class x1d extends FrameLayout {
    public final ewb a;
    public final FrameLayout b;
    public final zc0 c;
    public final lf0 d;
    public ShapeDrawable e;
    public final TextView f;
    public final w1d h;
    public final ImageView n;
    public TLRPC.User r;
    public String s;

    public x1d(ewb ewbVar, Context context, Runnable runnable, Runnable runnable2) {
        super(context);
        this.c = new zc0((ewb) null);
        this.a = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        frameLayout.setDuplicateParentStateEnabled(true);
        frameLayout.setPivotX(0.0f);
        frameLayout.setPivotY(0.0f);
        addView(frameLayout, b1f.c(-1.0f, -1));
        int i = jwb.a7;
        int w0 = jwb.w0(i, ewbVar);
        int w02 = jwb.w0(i, ewbVar);
        int i2 = jwb.i6;
        pg0 Z = jwb.Z(w0, jwb.v(w02, jwb.w0(i2, ewbVar)), am.M(32.0f), am.M(32.0f));
        dxb M = hxb.M(i);
        dxb p = hxb.p(i, i2);
        frameLayout.setBackground(Z);
        hxb.j(frameLayout, Z, M, p, ewbVar);
        n7f.b(this, 0.02f, 1.2f);
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.setRoundRadius(am.M(18.0f));
        frameLayout.addView(lf0Var, b1f.d(34, 34.0f, 19, 15.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTextSize(1, 14.0f);
        hxb.X(textView, jwb.G6, ewbVar);
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(am.o());
        frameLayout.addView(textView, b1f.d(-1, -2.0f, 51, 60.0f, 7.0f, 52.0f, 0.0f));
        w1d w1dVar = new w1d(this, context);
        this.h = w1dVar;
        frameLayout.addView(w1dVar, b1f.d(-1, -2.0f, 51, 60.0f, 26.0f, 52.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.n = imageView;
        imageView.setImageResource(2131232038);
        hxb.s(imageView, jwb.D6, ewbVar, PorterDuff.Mode.SRC_IN);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setScaleX(0.9f);
        imageView.setScaleY(0.9f);
        frameLayout.addView(imageView, b1f.d(24, 24.0f, 21, 0.0f, 0.0f, 14.0f, 0.0f));
        setOnClickListener(new vg(this, ewbVar, runnable, runnable2, (byte) 21));
    }

    public final void a(String str, TLRPC.User user) {
        long j;
        boolean z;
        TLRPC.User user2 = this.r;
        long j2 = 0;
        if (user2 == null) {
            j = 0;
        } else {
            j = user2.id;
        }
        if (user != null) {
            j2 = user.id;
        }
        if (j != j2) {
            z = true;
        } else {
            z = false;
        }
        this.r = user;
        this.s = str;
        setClickable(!TextUtils.isEmpty(str));
        TLRPC.User user3 = this.r;
        TextView textView = this.f;
        ImageView imageView = this.n;
        w1d w1dVar = this.h;
        lf0 lf0Var = this.d;
        if (user3 != null) {
            setClickable(true);
            setVisibility(0);
            TLRPC.User user4 = this.r;
            zc0 zc0Var = this.c;
            zc0Var.q(user4);
            lf0Var.g(this.r, zc0Var);
            textView.setText(rjc.r(this.r));
            if (!TextUtils.isEmpty(str)) {
                w1dVar.c(str, z);
                imageView.setVisibility(0);
                return;
            }
            w1dVar.c(null, z);
            imageView.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            setClickable(false);
            setVisibility(0);
            if (this.e == null) {
                ShapeDrawable K = jwb.K(am.M(34.0f), -1);
                this.e = K;
                hxb.x(lf0Var, K, jwb.Di, this.a, PorterDuff.Mode.SRC_IN);
            }
            lf0Var.setImageDrawable(new zo2(this.e, getContext().getResources().getDrawable(2131231837).mutate()));
            textView.setText(jh6.M0(2131742668, null));
            w1dVar.c(str, z);
            imageView.setVisibility(8);
        } else {
            setClickable(false);
            setVisibility(8);
            w1dVar.c(null, true);
        }
    }

    public float getContentBottom() {
        FrameLayout frameLayout = this.b;
        return (frameLayout.getScaleY() * (frameLayout.getHeight() - frameLayout.getPivotY())) + frameLayout.getPivotY() + frameLayout.getY();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        FrameLayout frameLayout = this.b;
        int round = Math.round((getMeasuredHeight() - (frameLayout.getScaleY() * frameLayout.getMeasuredHeight())) / 2.0f);
        frameLayout.layout(0, round, frameLayout.getMeasuredWidth(), frameLayout.getMeasuredHeight() + round);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        w1d w1dVar = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w1dVar.getLayoutParams();
        int ceil = ((int) Math.ceil(w1dVar.a())) + 1 + layoutParams.leftMargin + layoutParams.rightMargin;
        setMeasuredDimension(View.resolveSize(Math.max(getMeasuredWidth(), ceil), i), getMeasuredHeight());
        int max = Math.max(getMeasuredWidth(), ceil);
        float measuredWidth = getMeasuredWidth() / max;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        FrameLayout frameLayout = this.b;
        frameLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        frameLayout.setScaleX(measuredWidth);
        frameLayout.setScaleY(measuredWidth);
    }
}
