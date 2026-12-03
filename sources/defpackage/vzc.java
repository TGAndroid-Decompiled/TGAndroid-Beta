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
public final class vzc extends e {
    public final ArrayList a;
    public ScrollView b;
    public ImageView c;
    public LinearLayout d;
    public b61 e;
    public Runnable f;
    public boolean h;

    public vzc() {
        super(null);
        this.a = new ArrayList();
    }

    public final void Z() {
        ArrayList arrayList = this.a;
        if (arrayList.size() != 12 && arrayList.size() != 24) {
            return;
        }
        f1d f1dVar = new f1d(arrayList, new hqc(this, (byte) 20));
        f1dVar.setCurrentAccount(this.currentAccount);
        presentFragment(f1dVar);
    }

    public final void a0() {
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            Context context = this.d.getContext();
            ArrayList arrayList = this.a;
            boolean z = true;
            int size = (arrayList.size() + 1) / 2;
            this.d.addView(nzc.j0(0, size, this.resourceProvider, context, arrayList), sye.p(0, -2, 1.0f, 48));
            this.d.addView(new View(context), sye.o(10, 0));
            this.d.addView(nzc.j0(size, arrayList.size(), this.resourceProvider, context, arrayList), sye.p(0, -2, 1.0f, 48));
            b61 b61Var = this.e;
            if (b61Var != null) {
                if (arrayList.size() != 12 && arrayList.size() != 24) {
                    z = false;
                }
                b61Var.setEnabled(z);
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
        uub.h(wtb.d6, this.resourceProvider, frameLayout);
        this.fragmentView = frameLayout;
        ScrollView scrollView = new ScrollView(context);
        this.b = scrollView;
        scrollView.setFillViewport(true);
        this.b.setVerticalScrollBarEnabled(false);
        this.b.setClipToPadding(false);
        this.b.setPadding(0, pl.M(96.0f), 0, 0);
        frameLayout.addView(this.b, sye.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pl.M(36.0f), 0, pl.M(36.0f), pl.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.b.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.c;
        int i3 = wtb.G6;
        uub.s(imageView2, i3, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.c.setImageResource(2131231247);
        ImageView imageView3 = this.c;
        int i4 = wtb.i6;
        uub.R(imageView3, wtb.f0(wtb.v0(i4, this.resourceProvider), 3, -1), null, uub.M(i4), this.resourceProvider);
        this.c.setOnClickListener(new View.OnClickListener(this) {
            public final vzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vzc vzcVar = this.b;
                switch (b) {
                    case 0:
                        vzcVar.finishFragment();
                        return;
                    default:
                        vzcVar.Z();
                        return;
                }
            }
        });
        frameLayout.addView(this.c, sye.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        bf0 bf0Var = new bf0(context);
        bf0Var.setAspectFit(true);
        bf0Var.getImageReceiver().d = pl.u0();
        iw6.d0(pl.u0()).f2(bf0Var, "RestrictedEmoji", "📝", "100_100");
        bf0Var.getImageReceiver().N(1);
        linearLayout.addView(bf0Var, sye.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(1);
        uub.X(textView, i3, this.resourceProvider);
        if (this.h) {
            i = 2131742780;
        } else {
            i = 2131742703;
        }
        textView.setText(qf6.M0(i, null));
        TextView m = op8.m(linearLayout, textView, sye.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        uub.X(m, wtb.z6, this.resourceProvider);
        if (this.h) {
            i2 = 2131742779;
        } else {
            i2 = 2131742702;
        }
        m.setText(qf6.M0(i2, null));
        linearLayout.addView(m, sye.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.d = linearLayout2;
        linearLayout2.setOrientation(0);
        this.d.setGravity(1);
        linearLayout.addView(this.d, sye.t(-1, -2, 1, 4, 24, 4, 0));
        linearLayout.addView(new View(context), sye.l(1.0f, -1, 0));
        b61 b61Var = new b61(this.resourceProvider, context, true);
        this.e = b61Var;
        b61Var.f();
        this.e.setText(qf6.M0(2131742788, null));
        this.e.setOnClickListener(new View.OnClickListener(this) {
            public final vzc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                vzc vzcVar = this.b;
                switch (b) {
                    case 0:
                        vzcVar.finishFragment();
                        return;
                    default:
                        vzcVar.Z();
                        return;
                }
            }
        });
        linearLayout.addView(this.e, sye.t(-1, 48, 1, 0, 24, 0, 0));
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
            scrollView.setPadding(i, pl.M(96.0f) + i2, i3, i4);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pl.M(4.0f) + i;
            layoutParams.topMargin = pl.M(12.0f) + i2;
            this.c.setLayoutParams(layoutParams);
        }
    }
}
