package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.mediarouter.app.MediaRouteVolumeSlider;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
public final class y17 extends ig9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public w17 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final a27 x;

    public y17(a27 a27Var) {
        this.x = a27Var;
        Context context = a27Var.E;
        this.d = LayoutInflater.from(context);
        this.e = t4f.d(context, 2130968868);
        this.f = t4f.d(context, 2130968877);
        this.h = t4f.d(context, 2130968874);
        this.n = t4f.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(eh9 eh9Var) {
        this.x.M.values().remove(eh9Var);
    }

    public final void D(int i, View view) {
        y07 y07Var = new y07(i, view.getLayoutParams().height, view, (byte) 1);
        y07Var.setAnimationListener(new he(this, (byte) 2));
        y07Var.setDuration(this.s);
        y07Var.setInterpolator(this.w);
        view.startAnimation(y07Var);
    }

    public final Drawable E(m27 m27Var) {
        Uri uri = m27Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.E.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = m27Var.n;
        if (i != 1) {
            if (i != 2) {
                if (m27Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        c27 c27Var;
        a27 a27Var = this.x;
        ArrayList arrayList = a27Var.y;
        arrayList.clear();
        ArrayList arrayList2 = a27Var.w;
        ArrayList arrayList3 = new ArrayList();
        l27 l27Var = a27Var.r.a;
        o27.b();
        for (m27 m27Var : DesugarCollections.unmodifiableList(l27Var.b)) {
            pd3 b = a27Var.r.b(m27Var);
            if (b != null && (c27Var = (c27) b.b) != null && c27Var.d) {
                arrayList3.add(m27Var);
            }
        }
        HashSet hashSet = new HashSet(arrayList2);
        hashSet.removeAll(arrayList3);
        arrayList.addAll(hashSet);
        f();
    }

    public final void G() {
        String str;
        String str2;
        ArrayList arrayList = this.c;
        arrayList.clear();
        a27 a27Var = this.x;
        ArrayList arrayList2 = a27Var.x;
        Context context = a27Var.E;
        ArrayList arrayList3 = a27Var.w;
        this.r = new w17(a27Var.r, 1);
        ArrayList arrayList4 = a27Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new w17((m27) obj, 3));
            }
        } else {
            arrayList.add(new w17(a27Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                m27 m27Var = (m27) obj2;
                if (!arrayList4.contains(m27Var)) {
                    if (!z2) {
                        a27Var.r.getClass();
                        d27 a = m27.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new w17(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new w17(m27Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                m27 m27Var2 = (m27) obj3;
                m27 m27Var3 = a27Var.r;
                if (m27Var3 != m27Var2) {
                    if (!z) {
                        m27Var3.getClass();
                        d27 a2 = m27.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new w17(str, 2));
                        z = true;
                    }
                    arrayList.add(new w17(m27Var2, 4));
                }
            }
        }
        F();
    }

    @Override
    public final int b() {
        return this.c.size() + 1;
    }

    @Override
    public final int d(int i) {
        w17 w17Var;
        if (i == 0) {
            w17Var = this.r;
        } else {
            w17Var = (w17) this.c.get(i - 1);
        }
        return w17Var.b;
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        w17 w17Var;
        w17 w17Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        pd3 b;
        c27 c27Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            w17Var = this.r;
        } else {
            w17Var = (w17) arrayList.get(i - 1);
        }
        byte b2 = w17Var.b;
        boolean z3 = true;
        if (i == 0) {
            w17Var2 = this.r;
        } else {
            w17Var2 = (w17) arrayList.get(i - 1);
        }
        a27 a27Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        t17 t17Var = (t17) eh9Var;
                        View view = t17Var.v;
                        m27 m27Var = (m27) w17Var2.a;
                        t17Var.A = m27Var;
                        ImageView imageView = t17Var.w;
                        imageView.setVisibility(0);
                        t17Var.x.setVisibility(4);
                        y17 y17Var = t17Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(y17Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == m27Var) {
                            f3 = t17Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(t17Var, (byte) 11));
                        imageView.setImageDrawable(y17Var.E(m27Var));
                        t17Var.y.setText(m27Var.d);
                        return;
                    }
                    prb.a();
                    return;
                }
                a27Var.M.put(((m27) w17Var2.a).c, (s17) eh9Var);
                x17 x17Var = (x17) eh9Var;
                float f4 = x17Var.F;
                h6 h6Var = x17Var.H;
                ImageView imageView2 = x17Var.A;
                View view2 = x17Var.z;
                CheckBox checkBox = x17Var.E;
                m27 m27Var2 = (m27) w17Var2.a;
                y17 y17Var2 = x17Var.I;
                a27 a27Var2 = y17Var2.x;
                if (m27Var2 == a27Var2.r && DesugarCollections.unmodifiableList(m27Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(m27Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        m27 m27Var3 = (m27) it.next();
                        if (!a27Var2.w.contains(m27Var3)) {
                            m27Var2 = m27Var3;
                            break;
                        }
                    }
                }
                x17Var.t(m27Var2);
                imageView2.setImageDrawable(y17Var2.E(m27Var2));
                x17Var.C.setText(m27Var2.d);
                checkBox.setVisibility(0);
                boolean v = x17Var.v(m27Var2);
                if (a27Var2.y.contains(m27Var2) || ((x17Var.v(m27Var2) && DesugarCollections.unmodifiableList(a27Var2.r.v).size() < 2) || (x17Var.v(m27Var2) && ((b = a27Var2.r.b(m27Var2)) == null || ((c27Var = (c27) b.b) != null && !c27Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                x17Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = x17Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = x17Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = x17Var.D;
                if (v && !x17Var.v.e()) {
                    i2 = x17Var.G;
                }
                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                layoutParams.height = i2;
                relativeLayout.setLayoutParams(layoutParams);
                if (!z && !v) {
                    f = f4;
                } else {
                    f = 1.0f;
                }
                view2.setAlpha(f);
                if (!z && v) {
                    f2 = f4;
                } else {
                    f2 = 1.0f;
                }
                checkBox.setAlpha(f2);
                return;
            }
            ((v17) eh9Var).v.setText(w17Var2.a.toString());
            return;
        }
        a27Var.M.put(((m27) w17Var2.a).c, (s17) eh9Var);
        u17 u17Var = (u17) eh9Var;
        View view3 = u17Var.a;
        a27 a27Var3 = u17Var.B.x;
        if (a27Var3.j0 && DesugarCollections.unmodifiableList(a27Var3.r.v).size() > 1) {
            i2 = u17Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        m27 m27Var4 = (m27) w17Var2.a;
        u17Var.t(m27Var4);
        u17Var.z.setText(m27Var4.d);
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new t17(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    prb.a();
                    return null;
                }
                return new x17(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new v17(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new u17(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
