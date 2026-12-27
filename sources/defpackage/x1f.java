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
import java.util.Arrays;
import java.util.Collections;
import org.telegram.ui.ActionBar.e;
public final class x1f extends e {
    public final String[] a;
    public final int[] b;
    public final mre c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public z71 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public x1f(ArrayList arrayList, mre mreVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            po6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = mreVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = qz6.f(i2, i2, 1, arrayList2)) {
        }
        Collections.shuffle(arrayList2);
        while (true) {
            int[] iArr = this.b;
            if (i < iArr.length) {
                iArr[i] = ((Integer) arrayList2.get(i)).intValue();
                i++;
            } else {
                Arrays.sort(iArr);
                return;
            }
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        b6b b6bVar = new b6b(context, null);
        b6bVar.setDelegate(new oy0(this, (byte) 3));
        qsd.h(ord.X5, this.resourceProvider, b6bVar);
        this.fragmentView = b6bVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, an.M(96.0f), 0, 0);
        b6bVar.addView(this.e, tzg.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(an.M(36.0f), 0, an.M(36.0f), an.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = ord.A6;
        qsd.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231250);
        ImageView imageView3 = this.f;
        int i3 = ord.c6;
        qsd.R(imageView3, ord.d0(ord.u0(i3, this.resourceProvider), 3, -1), null, qsd.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final x1f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x1f x1fVar = this.b;
                switch (b) {
                    case 0:
                        x1fVar.finishFragment();
                        return;
                    default:
                        int[] iArr = x1fVar.b;
                        ArrayList arrayList = x1fVar.d;
                        if (!x1fVar.y && arrayList.size() == iArr.length) {
                            boolean z = a41.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((e2f) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                e2f e2fVar = (e2f) arrayList.get(i5);
                                boolean equalsIgnoreCase = x1fVar.a[iArr[i5]].equalsIgnoreCase(e2fVar.getWord());
                                if (!equalsIgnoreCase && e2fVar.w) {
                                    an.G3(e2fVar);
                                }
                                e2fVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x1fVar.y = true;
                                x1fVar.h0();
                                an.x1(x1fVar.fragmentView);
                                mre mreVar = x1fVar.c;
                                if (mreVar != null) {
                                    mreVar.run();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        b6bVar.addView(this.f, tzg.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.setAspectFit(true);
        vg0Var.getImageReceiver().d = an.u0();
        q57.e0(an.u0()).g2(vg0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        vg0Var.getImageReceiver().M(1);
        linearLayout.addView(vg0Var, tzg.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        g19.y(textView, i2, this.resourceProvider, null, 2131742365);
        TextView l = de9.l(linearLayout, textView, tzg.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        qsd.X(l, ord.t6, this.resourceProvider);
        int[] iArr = this.b;
        de9.q(null, null, 2131742364, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, tzg.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, tzg.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((e2f) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            e2f e2fVar = new e2f(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                e2fVar.setText((String) arrayList.get(i5));
            }
            e2fVar.setOnTextChangedListener(new mre(this, (byte) 20));
            e2fVar.setOnNextListener(new uud(this, i5, e2fVar, (byte) 11));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(e2fVar, tzg.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(e2fVar);
        }
        linearLayout.addView(new View(context), tzg.l(1.0f, -1, 0));
        z71 z71Var = new z71(this.resourceProvider, context, true);
        this.h = z71Var;
        z71Var.f();
        this.h.setText(qo6.M0(2131742597, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final x1f b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x1f x1fVar = this.b;
                switch (b) {
                    case 0:
                        x1fVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = x1fVar.b;
                        ArrayList arrayList3 = x1fVar.d;
                        if (!x1fVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = a41.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((e2f) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                e2f e2fVar2 = (e2f) arrayList3.get(i52);
                                boolean equalsIgnoreCase = x1fVar.a[iArr2[i52]].equalsIgnoreCase(e2fVar2.getWord());
                                if (!equalsIgnoreCase && e2fVar2.w) {
                                    an.G3(e2fVar2);
                                }
                                e2fVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x1fVar.y = true;
                                x1fVar.h0();
                                an.x1(x1fVar.fragmentView);
                                mre mreVar = x1fVar.c;
                                if (mreVar != null) {
                                    mreVar.run();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout.addView(this.h, tzg.t(-1, 48, 1, 0, 24, 0, 0));
        h0();
        return this.fragmentView;
    }

    public final void h0() {
        boolean z;
        int i;
        if (this.h == null) {
            return;
        }
        ArrayList arrayList = this.d;
        boolean z2 = false;
        if (arrayList.size() == this.b.length) {
            z = true;
        } else {
            z = false;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z &= !((e2f) obj).getWord().isEmpty();
        }
        z71 z71Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        z71Var.setVisibility(i);
        z71 z71Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        z71Var2.setEnabled(z2);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.r = i;
        this.s = i2;
        this.w = i3;
        this.x = i4;
        ScrollView scrollView = this.e;
        if (scrollView != null) {
            scrollView.setPadding(i, an.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = an.M(4.0f) + i;
            layoutParams.topMargin = an.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
