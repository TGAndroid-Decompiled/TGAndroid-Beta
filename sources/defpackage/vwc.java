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
public final class vwc extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public c61 e;
    public Runnable f;
    public boolean h;

    public vwc() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        yxc yxcVar = new yxc(arrayList, new boc(this, (byte) 16));
        yxcVar.setCurrentAccount(this.currentAccount);
        presentFragment(yxcVar);
    }

    public final void a0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(mwc.j0(0, size, this.resourceProvider, context, arrayList), dve.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), dve.o(10, 0));
            this.d.addView(mwc.j0(size, arrayList.size(), this.resourceProvider, context, arrayList), dve.p(0, -2, 1.0f, 48));
            c61 c61Var = this.e;
            if (c61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                c61Var.setEnabled(z);
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        int i2;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        FrameLayout frameLayout = new FrameLayout(context);
        asb.h(brb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, hm.L(96.0f), 0, 0);
        frameLayout.addView(this.b, dve.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(36.0f), 0, hm.L(36.0f), hm.L(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = brb.G6;
        asb.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231245);
        ImageView imageView3 = this.c;
        int i4 = brb.i6;
        asb.R(imageView3, brb.f0(brb.v0(i4, this.resourceProvider), 3, -1), null, asb.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final vwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vwc vwcVar = this.b;
                switch (b) {
                    case 0:
                        vwcVar.finishFragment();
                        return;
                    default:
                        vwcVar.Z();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, dve.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        df0Var.setAspectFit(true);
        df0Var.getImageReceiver().d = hm.t0();
        iu6.d0(hm.t0()).f2(df0Var, "RestrictedEmoji", "📝", "100_100");
        df0Var.getImageReceiver().N(1);
        linearLayout.addView(df0Var, dve.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        asb.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742765;
        } else {
            i = 2131742688;
        }
        textView.setText(nd6.M0(i, null));
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        asb.X(m, brb.z6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742764;
        } else {
            i2 = 2131742687;
        }
        m.setText(nd6.M0(i2, null));
        linearLayout.addView(m, dve.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, dve.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), dve.l(1.0f, -1, 0));
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.e = c61Var;
        c61Var.f();
        this.e.setText(nd6.M0(2131742773, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final vwc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vwc vwcVar = this.b;
                switch (b) {
                    case 0:
                        vwcVar.finishFragment();
                        return;
                    default:
                        vwcVar.Z();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, dve.t(-1, 48, 1, 0, 24, 0, 0));
        a0();
        return this.fragmentView;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        ScrollView scrollView = this.b;
        if (scrollView != null) {
            scrollView.setPadding(i, hm.L(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = hm.L(4.0f) + i;
            layoutParams.topMargin = hm.L(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
