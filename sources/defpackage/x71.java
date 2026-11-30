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
public abstract class x71 extends FrameLayout implements hqb, nm7 {
    public static final int H = 0;
    public boolean E;
    public final fb F;
    public m71 G;
    public final gd0 a;
    public final ArrayList b;
    public final FrameLayout c;
    public final llc d;
    public final e e;
    public final ArrayList f;
    public e71 h;
    public final mlc n;
    public final v71[] r;
    public l71 s;
    public int w;
    public final ina x;
    public int y;

    public x71(Context context, e eVar, sz4 sz4Var, ina inaVar) {
        super(context);
        mlc p99Var;
        float f;
        this.b = new ArrayList();
        this.f = new ArrayList();
        v71[] v71VarArr = new v71[5];
        this.r = v71VarArr;
        this.F = new fb(this, (byte) 1);
        this.e = eVar;
        this.x = inaVar;
        if (inaVar != null) {
            setClipChildren(false);
            setClipToPadding(false);
        }
        v71VarArr[0] = new v71(sc6.M0(2131750753, null), 0, new n71(this));
        v71VarArr[1] = new v71(sc6.M0(2131748397, null), 1, new s71(this));
        v71VarArr[2] = new v71(sc6.M0(2131745134, null), 2, new p71(this));
        v71VarArr[3] = new v71(sc6.M0(2131748065, null), 3, new u71(this));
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
        if (inaVar == null) {
            p99Var = new mlc(getContext(), null);
        } else {
            p99Var = new p99(context, eVar.getResourceProvider(), inaVar);
        }
        this.n = p99Var;
        p99Var.setAllowDisallowInterceptTouch(false);
        if (sz4Var != null) {
            sz4Var.c(p99Var);
        }
        if (sz4Var == null && inaVar == null) {
            f = 48.0f;
        } else {
            f = 0.0f;
        }
        addView(p99Var, que.d(-1, -1.0f, 48, 0.0f, f, 0.0f, 0.0f));
        llc l = p99Var.l(sz4Var != null ? -2 : 3, true);
        this.d = l;
        frameLayout.addView(l, que.c(48.0f, -1));
        if (sz4Var != null) {
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        }
        addView(frameLayout, que.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        p99Var.setAdapter(new i71(this, context, sz4Var, eVar, inaVar));
        LinearLayout linearLayout = new LinearLayout(context);
        nrb.h(pqb.d6, null, linearLayout);
        linearLayout.setAlpha(0.0f);
        linearLayout.setClickable(true);
        addView(linearLayout, que.c(48.0f, -1));
        gl.U3(linearLayout, false, 1.0f, true, false);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        gd0 gd0Var = new gd0(true);
        this.a = gd0Var;
        imageView.setImageDrawable(gd0Var);
        int i2 = pqb.y8;
        gd0Var.a(pqb.w0(null, i2, false));
        int i3 = pqb.z8;
        hf0 f0 = pqb.f0(pqb.w0(null, i3, false), 1, -1);
        jrb M = nrb.M(i3);
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, null);
        imageView.setContentDescription(sc6.M0(2131751998, null));
        linearLayout.addView(imageView, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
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
        hn hnVar = new hn(context, true, true, true);
        hnVar.setTextSize(gl.M(18.0f));
        hnVar.setTypeface(gl.o());
        nrb.U(hnVar, i2, null);
        linearLayout.addView(hnVar, que.m(1.0f, 0, -1, 18, 0, 0));
        this.b.add(hnVar);
        r7 r7Var = new r7(context, null, pqb.w0(null, i3, false), pqb.w0(null, i2, false), false, null);
        r7Var.setIcon(2131232100);
        if (r7Var.getBackground() != null) {
            Drawable background = r7Var.getBackground();
            jrb M2 = nrb.M(i3);
            r7Var.setBackground(background);
            nrb.j(r7Var, background, null, M2, null);
        }
        if (r7Var.getIconView() != null) {
            nrb.s(r7Var.getIconView(), i2, null, PorterDuff.Mode.SRC_IN);
        }
        r7Var.setContentDescription(sc6.M0(2131751555, null));
        r7Var.setDuplicateParentStateEnabled(false);
        linearLayout.addView(r7Var, new LinearLayout.LayoutParams(gl.M(54.0f), -1));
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

    public final l99 a(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof w71) {
            return ((w71) view).a;
        }
        return (l99) view;
    }

    public final void b(d71 d71Var, o71 o71Var) {
        boolean z;
        l99 listView = getListView();
        if (o71Var.e == 2) {
            if (listView.getAdapter() instanceof p71) {
                p71 p71Var = (p71) listView.getAdapter();
                PhotoViewer q0 = PhotoViewer.q0();
                e eVar = this.e;
                q0.T1(null, eVar, null);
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
                    gl.t2(file2, file2.getName(), null, eVar.getParentActivity(), null, false);
                } else {
                    ArrayList arrayList = new ArrayList();
                    String path = file2.getPath();
                    if (d71Var.d == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new rp6(0, path, 0, z, 0, 0));
                    PhotoViewer.q0().o1(arrayList, 0, -1, false, this.s, null);
                }
            } else {
                return;
            }
        }
        if (o71Var.e == 3) {
            if (MediaController.z().H(d71Var.f)) {
                if (!MediaController.z().G()) {
                    MediaController.z().V(d71Var.f, true);
                    return;
                } else {
                    MediaController.z().W(d71Var.f);
                    return;
                }
            }
            MediaController.z().W(d71Var.f);
        }
    }

    public final void c(q71 q71Var, s71 s71Var, l99 l99Var) {
        ArrayList arrayList = s71Var.e;
        PhotoViewer.q0().T1(null, this.e, null);
        l71 l71Var = this.s;
        if (l71Var == null) {
            l71Var = new l71(this);
            this.s = l71Var;
        }
        l71Var.a = l99Var;
        if (arrayList.indexOf(q71Var) >= 0) {
            PhotoViewer.q0().o1(s71Var.r, arrayList.indexOf(q71Var), -1, false, this.s, null);
        }
    }

    public final void d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x71.d():void");
    }

    public final void e() {
        int i = 0;
        while (true) {
            mlc mlcVar = this.n;
            if (i < mlcVar.getViewPages().length) {
                l99 a = a(mlcVar.getViewPages()[i]);
                if (a != null) {
                    gl.W3(a);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public l99 getListView() {
        return a(this.n.getCurrentView());
    }

    public mlc getViewPager() {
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
            this.a.a(pqb.w0(null, pqb.y8, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
