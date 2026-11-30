package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public abstract class x71 extends FrameLayout implements qrb, pn7 {
    public static final int H = 0;
    public boolean E;
    public final gb F;
    public m71 G;
    public final gd0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final tmc d;
    public final e e;
    public final ArrayList f;
    public e71 h;
    public final umc n;
    public final v71[] r;
    public l71 s;
    public int w;
    public final poa x;
    public int y;

    public x71(Context context, e eVar, n05 n05Var, poa poaVar) {
        super(context);
        umc va9Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        v71[] v71VarArr = new v71[5];
        this.r = v71VarArr;
        this.F = new gb(this, (byte) 1);
        this.e = eVar;
        this.x = poaVar;
        if (poaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        v71VarArr[0] = new v71(xd6.M0(2131750753, null), 0, new n71(this));
        v71VarArr[1] = new v71(xd6.M0(2131748397, null), 1, new s71(this));
        v71VarArr[2] = new v71(xd6.M0(2131745134, null), 2, new p71(this));
        v71VarArr[3] = new v71(xd6.M0(2131748065, null), 3, new u71(this));
        int i = 0;
        while (true) {
            v71[] v71VarArr2 = this.r;
            if (i >= v71VarArr2.length) {
                break;
            }
            v71 v71Var = v71VarArr2[i];
            if (v71Var != null) {
                this.f.add(i, v71Var);
            }
            i++;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        if (poaVar == null) {
            va9Var = new umc(getContext(), null);
        } else {
            va9Var = new va9(context, eVar.getResourceProvider(), poaVar);
        }
        this.n = va9Var;
        va9Var.setAllowDisallowInterceptTouch(false);
        if (n05Var != null) {
            n05Var.c(va9Var);
        }
        if (n05Var == null && poaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(va9Var, rwe.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        tmc l = va9Var.l(n05Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, rwe.c(48.0f, -1));
        if (n05Var != null) {
            frameLayout.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
        }
        addView(frameLayout, rwe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        va9Var.setAdapter(new i71(this, context, n05Var, eVar, poaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        vsb.h(xrb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, rwe.c(48.0f, -1));
        hl.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        this.a = gd0Var;
        imageView.setImageDrawable(gd0Var);
        int i2 = xrb.y8;
        gd0Var.a(xrb.w0(null, i2, false));
        int i3 = xrb.z8;
        hf0 f0 = xrb.f0(xrb.w0(null, i3, false), 1, -1);
        rsb M = vsb.M(i3);
        imageView.setBackground(f0);
        vsb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(xd6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
        this.b.add(imageView);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final x71 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x71 x71Var = this.b;
                switch (b) {
                    case 0:
                        x71Var.G.v();
                        return;
                    default:
                        x71Var.G.clear();
                        return;
                }
            }
        });
        in inVar = new in(context, true, true, true);
        inVar.setTextSize(hl.M(18.0f));
        inVar.setTypeface(hl.o());
        vsb.U(inVar, i2, null);
        linearLayout.addView(inVar, rwe.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(inVar);
        r7 r7Var = new r7(context, null, xrb.w0(null, i3, false), xrb.w0(null, i2, false), false, null);
        r7Var.setIcon(2131232100);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            rsb M2 = vsb.M(i3);
            r7Var.setBackground(background);
            vsb.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            vsb.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(xd6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(hl.M(54.0f), -1));
        this.b.add(r7Var);
        r7Var.setOnClickListener(new View.OnClickListener(this) {
            public final x71 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x71 x71Var = this.b;
                switch (b) {
                    case 0:
                        x71Var.G.v();
                        return;
                    default:
                        x71Var.G.clear();
                        return;
                }
            }
        });
    }

    public final ra9 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof w71) {
            return ((w71) view).a;
        }
        return (ra9) view;
    }

    public final void b(d71 d71Var, o71 o71Var) {
        boolean z;
        ra9 listView = getListView();
        if (o71Var.e == 2) {
            if (listView.getAdapter() instanceof p71) {
                p71 p71Var = (p71) listView.getAdapter();
                PhotoViewer r0 = PhotoViewer.r0();
                e eVar = this.e;
                r0.T1(null, eVar, null);
                l71 l71Var = this.s;
                if (l71Var == null) {
                    l71Var = new l71(this);
                    this.s = l71Var;
                }
                l71Var.a = listView;
                File file = d71Var.a;
                File file2 = d71Var.a;
                String lowerCase = file.getName().toLowerCase();
                if (!file.getName().endsWith("mp4") && !file.getName().endsWith(".jpg") && !lowerCase.endsWith(".jpeg") && !lowerCase.endsWith(".png") && !lowerCase.endsWith(".gif")) {
                    hl.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (d71Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new uq6(0, path, 0, z, 0, 0));
                    PhotoViewer.r0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (o71Var.e == 3) {
            if (MediaController.z().H(d71Var.f)) {
                if (!MediaController.z().G()) {
                    MediaController.z().U(d71Var.f, true);
                    return;
                } else {
                    MediaController.z().V(d71Var.f);
                    return;
                }
            }
            MediaController.z().V(d71Var.f);
        }
    }

    public final void c(q71 q71Var, s71 s71Var, ra9 ra9Var) {
        ArrayList arrayList = s71Var.e;
        PhotoViewer.r0().T1(null, this.e, null);
        l71 l71Var = this.s;
        if (l71Var == null) {
            l71Var = new l71(this);
            this.s = l71Var;
        }
        l71Var.a = ra9Var;
        if (arrayList.indexOf(q71Var) >= 0) {
            PhotoViewer.r0().o1(s71Var.r, arrayList.indexOf(q71Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x71.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            umc umcVar = this.n;
            if (i < umcVar.getViewPages().length) {
                ra9 a = a(umcVar.getViewPages()[i]);
                if (a != null) {
                    hl.W3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public ra9 getListView() {
        return a(this.n.getCurrentView());
    }

    public umc getViewPager() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this.F);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.F);
    }

    @Override
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }

    public void setCacheModel(e71 e71Var) {
        this.h = e71Var;
        d();
    }

    public void setDelegate(m71 m71Var) {
        this.G = m71Var;
    }

    public void setTargetTabsPosition(int i) {
        this.y = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.a.a(xrb.w0(null, xrb.y8, false));
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
