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
public final class yxc extends e {
    public final String[] a;
    public final int[] b;
    public final boc c;
    public final ArrayList d;
    public ScrollView e;
    public ImageView f;
    public c61 h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public yxc(ArrayList arrayList, boc bocVar) {
        super(null);
        this.b = new int[3];
        this.d = new ArrayList();
        int i = 0;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.a = strArr;
        if (strArr.length != 12 && strArr.length != 24) {
            no5.i("Expected a 12- or 24-word recovery phrase");
            throw null;
        }
        this.c = bocVar;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < this.a.length; i2 = te4.g(i2, i2, 1, arrayList2)) {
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

    public final void Z() {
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
            z &= !((eyc) obj).getWord().isEmpty();
        }
        c61 c61Var = this.h;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        c61Var.setVisibility(i);
        c61 c61Var2 = this.h;
        if (z && !this.y) {
            z2 = true;
        }
        c61Var2.setEnabled(z2);
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setOccupyStatusBar(false);
        rpa rpaVar = new rpa(context, null);
        rpaVar.setDelegate(new xw0(this, (byte) 3));
        asb.h(brb.d6, this.resourceProvider, rpaVar);
        this.fragmentView = rpaVar;
        ScrollView scrollView = new ScrollView(context);
        this.e = scrollView;
        scrollView.setFillViewport(true);
        this.e.setVerticalScrollBarEnabled(false);
        this.e.setClipToPadding(false);
        this.e.setPadding(0, hm.L(96.0f), 0, 0);
        rpaVar.addView(this.e, dve.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(hm.L(36.0f), 0, hm.L(36.0f), hm.L(24.0f));
        linearLayout.setClipToPadding(false);
        this.e.addView(linearLayout, new FrameLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView2 = this.f;
        int i2 = brb.G6;
        asb.s(imageView2, i2, this.resourceProvider, PorterDuff.Mode.SRC_IN);
        this.f.setImageResource(2131231245);
        ImageView imageView3 = this.f;
        int i3 = brb.i6;
        asb.R(imageView3, brb.f0(brb.v0(i3, this.resourceProvider), 3, -1), null, asb.M(i3), this.resourceProvider);
        this.f.setOnClickListener(new View.OnClickListener(this) {
            public final yxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yxc yxcVar = this.b;
                switch (b) {
                    case 0:
                        yxcVar.finishFragment();
                        return;
                    default:
                        int[] iArr = yxcVar.b;
                        ArrayList arrayList = yxcVar.d;
                        if (!yxcVar.y && arrayList.size() == iArr.length) {
                            boolean z = f21.a;
                            int size = arrayList.size();
                            int i4 = 0;
                            while (i4 < size) {
                                Object obj = arrayList.get(i4);
                                i4++;
                                if (((eyc) obj).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i5 = 0; i5 < iArr.length; i5++) {
                                eyc eycVar = (eyc) arrayList.get(i5);
                                boolean equalsIgnoreCase = yxcVar.a[iArr[i5]].equalsIgnoreCase(eycVar.getWord());
                                if (!equalsIgnoreCase && eycVar.w) {
                                    hm.B3(eycVar);
                                }
                                eycVar.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                yxcVar.y = true;
                                yxcVar.Z();
                                hm.t1(yxcVar.fragmentView);
                                boc bocVar = yxcVar.c;
                                if (bocVar != null) {
                                    bocVar.run();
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
        rpaVar.addView(this.f, dve.d(48, 48.0f, 51, 4.0f, 12.0f, 0.0f, 0.0f));
        df0 df0Var = new df0(context);
        df0Var.setAspectFit(true);
        df0Var.getImageReceiver().d = hm.t0();
        iu6.d0(hm.t0()).f2(df0Var, "RestrictedEmoji", "👨\u200d🏫", "100_100");
        df0Var.getImageReceiver().N(1);
        linearLayout.addView(df0Var, dve.t(100, 100, 1, 0, 0, 0, 12));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(1);
        um8.x(textView, i2, this.resourceProvider, null, 2131742604);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 1, 32, 0, 32, 10), context);
        m.setTextSize(1, 14.0f);
        m.setGravity(1);
        asb.X(m, brb.z6, this.resourceProvider);
        int[] iArr = this.b;
        mk9.r(null, null, 2131742603, new Object[]{Integer.valueOf(iArr[0] + 1), Integer.valueOf(iArr[1] + 1), Integer.valueOf(iArr[2] + 1)}, m);
        linearLayout.addView(m, dve.t(-1, -2, 1, 32, 0, 32, 8));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(1);
        linearLayout2.setClipChildren(false);
        linearLayout.addView(linearLayout2, dve.t(-1, -2, 1, 0, 16, 0, 0));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.d;
        int size = arrayList2.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            arrayList.add(((eyc) obj).getWord());
        }
        arrayList2.clear();
        for (int i5 = 0; i5 < iArr.length; i5++) {
            eyc eycVar = new eyc(iArr[i5], this.resourceProvider, context, false);
            if (i5 < arrayList.size()) {
                eycVar.setText((String) arrayList.get(i5));
            }
            eycVar.setOnTextChangedListener(new boc(this, (byte) 18));
            eycVar.setOnNextListener(new qsc(this, i5, eycVar, (byte) 4));
            if (i5 == 0) {
                i = 0;
            } else {
                i = 12;
            }
            linearLayout2.addView(eycVar, dve.t(-1, 50, 1, 0, i, 0, 0));
            arrayList2.add(eycVar);
        }
        linearLayout.addView(new View(context), dve.l(1.0f, -1, 0));
        c61 c61Var = new c61(this.resourceProvider, context, true);
        this.h = c61Var;
        c61Var.f();
        this.h.setText(nd6.M0(2131742773, null));
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final yxc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                yxc yxcVar = this.b;
                switch (b) {
                    case 0:
                        yxcVar.finishFragment();
                        return;
                    default:
                        int[] iArr2 = yxcVar.b;
                        ArrayList arrayList3 = yxcVar.d;
                        if (!yxcVar.y && arrayList3.size() == iArr2.length) {
                            boolean z = f21.a;
                            int size2 = arrayList3.size();
                            int i42 = 0;
                            while (i42 < size2) {
                                Object obj2 = arrayList3.get(i42);
                                i42++;
                                if (((eyc) obj2).getWord().isEmpty()) {
                                    return;
                                }
                            }
                            boolean z2 = true;
                            for (int i52 = 0; i52 < iArr2.length; i52++) {
                                eyc eycVar2 = (eyc) arrayList3.get(i52);
                                boolean equalsIgnoreCase = yxcVar.a[iArr2[i52]].equalsIgnoreCase(eycVar2.getWord());
                                if (!equalsIgnoreCase && eycVar2.w) {
                                    hm.B3(eycVar2);
                                }
                                eycVar2.setError(!equalsIgnoreCase);
                                z2 &= equalsIgnoreCase;
                            }
                            if (z2) {
                                yxcVar.y = true;
                                yxcVar.Z();
                                hm.t1(yxcVar.fragmentView);
                                boc bocVar = yxcVar.c;
                                if (bocVar != null) {
                                    bocVar.run();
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
        linearLayout.addView(this.h, dve.t(-1, 48, 1, 0, 24, 0, 0));
        Z();
        return this.fragmentView;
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
            scrollView.setPadding(i, hm.L(96.0f) + i2, i3, i4 + this.n);
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.leftMargin = hm.L(4.0f) + i;
            layoutParams.topMargin = hm.L(12.0f) + i2;
            this.f.setLayoutParams(layoutParams);
        }
    }
}
