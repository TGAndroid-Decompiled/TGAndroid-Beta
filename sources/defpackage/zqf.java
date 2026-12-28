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
public final class zqf extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public v61 e;
    public Runnable f;
    public boolean h;

    public zqf() {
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
        cke.h(aje.X5, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, nm.M(96.0f), 0, 0);
        frameLayout.addView(this.b, nqh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(nm.M(36.0f), 0, nm.M(36.0f), nm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = aje.A6;
        cke.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231250);
        ImageView imageView3 = this.c;
        int i4 = aje.c6;
        cke.R(imageView3, aje.d0(aje.u0(i4, this.resourceProvider), 3, -1), null, cke.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final zqf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zqf zqfVar = this.b;
                switch (b) {
                    case 0:
                        zqfVar.finishFragment();
                        return;
                    default:
                        zqfVar.h0();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, nqh.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.setAspectFit(true);
        cg0Var.getImageReceiver().d = nm.u0();
        sy6.e0(nm.u0()).g2(cg0Var, "RestrictedEmoji", "📝", "100_100");
        cg0Var.getImageReceiver().M(1);
        linearLayout.addView(cg0Var, nqh.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(1);
        cke.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742589;
        } else {
            i = 2131742512;
        }
        textView.setText(ki6.M0(i, null));
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        cke.X(l, aje.t6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742588;
        } else {
            i2 = 2131742511;
        }
        l.setText(ki6.M0(i2, null));
        linearLayout.addView(l, nqh.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, nqh.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), nqh.l(1.0f, -1, 0));
        v61 v61Var = new v61(this.resourceProvider, context, true);
        this.e = v61Var;
        v61Var.f();
        this.e.setText(ki6.M0(2131742597, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final zqf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                zqf zqfVar = this.b;
                switch (b) {
                    case 0:
                        zqfVar.finishFragment();
                        return;
                    default:
                        zqfVar.h0();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, nqh.t(-1, 48, 1, 0, 24, 0, 0));
        i0();
        return this.fragmentView;
    }

    public final void h0() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        jsf jsfVar = new jsf(arrayList, new ehf(this, (byte) 20));
        jsfVar.setCurrentAccount(this.currentAccount);
        presentFragment(jsfVar);
    }

    public final void i0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(sqf.r0(0, size, this.resourceProvider, context, arrayList), nqh.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), nqh.o(10, 0));
            this.d.addView(sqf.r0(size, arrayList.size(), this.resourceProvider, context, arrayList), nqh.p(0, -2, 1.0f, 48));
            v61 v61Var = this.e;
            if (v61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                v61Var.setEnabled(z);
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
            scrollView.setPadding(i, nm.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = nm.M(4.0f) + i;
            layoutParams.topMargin = nm.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
