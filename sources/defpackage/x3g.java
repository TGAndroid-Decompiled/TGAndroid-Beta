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
public final class x3g extends e {
    public final String[] a;
    public final int[] b;
    public final tof c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public k61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public x3g(ArrayList arrayList, tof tofVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            qf6.j("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = tofVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = zo6.h(i2, i2, 1, arrayList2)) {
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
        cqa cqaVar = new cqa(context, null);
        cqaVar.setDelegate(new dx0(this, (byte) 3));
        bwe.h(ave.X5, this.resourceProvider, cqaVar);
        this.fragmentView = cqaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, pm.M(96.0f), 0, 0);
        cqaVar.addView(this.e, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(pm.M(36.0f), 0, pm.M(36.0f), pm.M(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = ave.A6;
        bwe.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231250);
        ImageView imageView3 = this.f;
        int i3 = ave.c6;
        bwe.R(imageView3, ave.d0(ave.u0(i3, this.resourceProvider), 3, -1), null, bwe.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final x3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x3g x3gVar = this.b;
                switch (b) {
                    case 0:
                        x3gVar.finishFragment();
                        return;
                    default:
                        int[] iArr = x3gVar.b;
                        ArrayList arrayList = x3gVar.d;
                        if (!x3gVar.y && arrayList.size() == iArr.length) {
                            boolean z = n21.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((d4g) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                d4g d4gVar = (d4g) arrayList.get(i5);
                                boolean equalsIgnoreCase = x3gVar.a[iArr[i5]].equalsIgnoreCase(d4gVar.getWord());
                                if (!equalsIgnoreCase && d4gVar.w) {
                                    pm.G3(d4gVar);
                                }
                                d4gVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x3gVar.y = true;
                                x3gVar.e0();
                                pm.x1(x3gVar.fragmentView);
                                tof tofVar = x3gVar.c;
                                if (tofVar != null) {
                                    tofVar.run();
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
        cqaVar.addView(this.f, g2i.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(context);
        wf0Var.setAspectFit(true);
        wf0Var.getImageReceiver().d = pm.u0();
        cw6.e0(pm.u0()).g2(wf0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        wf0Var.getImageReceiver().M(1);
        linearLayout.addView(wf0Var, g2i.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        textView.setGravity(1);
        qp8.y(textView, i2, this.resourceProvider, null, 2131742328);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 1, 32, 0, 32, 10), context);
        l.setTextSize(1, 14.0f);
        l.setGravity(1);
        bwe.X(l, ave.t6, this.resourceProvider);
        int[] iArr = this.b;
        dd8.p(null, null, 2131742327, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, l);
        linearLayout.addView(l, g2i.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, g2i.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((d4g) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            d4g d4gVar = new d4g(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                d4gVar.setText((String) arrayList.get(i5));
            }
            d4gVar.setOnTextChangedListener(new tof(this, (byte) 28));
            d4gVar.setOnNextListener(new i0f(this, i5, d4gVar, (byte) 10));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(d4gVar, g2i.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(d4gVar);
        }
        linearLayout.addView(new View(context), g2i.l(1.0f, -1, 0));
        k61 k61Var = new k61(this.resourceProvider, context, true);
        this.h = k61Var;
        k61Var.f();
        this.h.setText(rf6.M0(2131742560, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final x3g b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x3g x3gVar = this.b;
                switch (b) {
                    case 0:
                        x3gVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = x3gVar.b;
                        ArrayList arrayList3 = x3gVar.d;
                        if (!x3gVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = n21.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((d4g) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                d4g d4gVar2 = (d4g) arrayList3.get(i52);
                                boolean equalsIgnoreCase = x3gVar.a[iArr2[i52]].equalsIgnoreCase(d4gVar2.getWord());
                                if (!equalsIgnoreCase && d4gVar2.w) {
                                    pm.G3(d4gVar2);
                                }
                                d4gVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                x3gVar.y = true;
                                x3gVar.e0();
                                pm.x1(x3gVar.fragmentView);
                                tof tofVar = x3gVar.c;
                                if (tofVar != null) {
                                    tofVar.run();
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
        linearLayout.addView(this.h, g2i.t(-1, 48, 1, 0, 24, 0, 0));
        e0();
        return this.fragmentView;
    }

    public final void e0() {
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
            z &= !((d4g) obj).getWord().isEmpty();
        }
        k61 k61Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        k61Var.setVisibility(i);
        k61 k61Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        k61Var2.setEnabled(z2);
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
            scrollView.setPadding(i, pm.M(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = pm.M(4.0f) + i;
            layoutParams.topMargin = pm.M(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
