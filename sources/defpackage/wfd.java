package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class wfd extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public d81 e;
    public Runnable f;
    public boolean h;

    public wfd() {
        super(null);
        this.a = new ArrayList();
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        f8c.h(d7c.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, cn.M(96.0f), 0, 0);
        frameLayout.addView(this.b, eff.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(cn.M(36.0f), 0, cn.M(36.0f), cn.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = d7c.A6;
        f8c.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231250);
        ImageView imageView3 = this.c;
        int i4 = d7c.c6;
        f8c.R(imageView3, d7c.d0(d7c.u0(i4, this.resourceProvider), 3, -1), null, f8c.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final wfd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wfd wfdVar = this.b;
                switch (b) {
                    case 0:
                        wfdVar.finishFragment();
                        return;
                    default:
                        wfdVar.g0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, eff.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.setAspectFit(true);
        yg0Var.getImageReceiver().d = cn.u0();
        i57.e0(cn.u0()).g2(yg0Var, "RestrictedEmoji", "📝", "100_100");
        yg0Var.getImageReceiver().M(1);
        linearLayout.addView(yg0Var, eff.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(cn.o());
        textView.setGravity(1);
        f8c.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742589;
        } else {
            i = 2131742512;
        }
        textView.setText(uo6.M0(i, null));
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        f8c.X(l, d7c.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742588;
        } else {
            i2 = 2131742511;
        }
        l.setText(uo6.M0(i2, null));
        linearLayout.addView(l, eff.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, eff.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), eff.l(1.0f, -1, 0));
        d81 d81Var = new d81(this.resourceProvider, context, true);
        this.e = d81Var;
        d81Var.f();
        this.e.setText(uo6.M0(2131742597, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final wfd b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wfd wfdVar = this.b;
                switch (b) {
                    case 0:
                        wfdVar.finishFragment();
                        return;
                    default:
                        wfdVar.g0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, eff.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void g0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        ghd ghdVar = new ghd(arrayList, new z5d(this, (byte) 19));
        ghdVar.setCurrentAccount(this.currentAccount);
        presentFragment(ghdVar);
    }

    public final void h0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(pfd.q0(0, size, this.resourceProvider, context, arrayList), eff.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), eff.o(10, 0));
            this.d.addView(pfd.q0(size, arrayList.size(), this.resourceProvider, context, arrayList), eff.p(0, -2, 1.0f, 48));
            d81 d81Var = this.e;
            if (d81Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                d81Var.setEnabled(z);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, cn.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = cn.M(4.0f) + i;
            layoutParams.topMargin = cn.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
