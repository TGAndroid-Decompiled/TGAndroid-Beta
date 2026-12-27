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
public final class x87 extends to9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public v87 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final z87 x;

    public x87(z87 z87Var) {
        this.x = z87Var;
        Context context = z87Var.H;
        this.d = LayoutInflater.from(context);
        this.e = k1h.d(context, 2130968868);
        this.f = k1h.d(context, 2130968877);
        this.h = k1h.d(context, 2130968874);
        this.n = k1h.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(pp9 pp9Var) {
        this.x.P.values().remove(pp9Var);
    }

    public final void D(int i, View view) {
        x77 x77Var = new x77(i, view.getLayoutParams().height, view, (byte) 1);
        x77Var.setAnimationListener(new hf(this, (byte) 2));
        x77Var.setDuration(this.s);
        x77Var.setInterpolator(this.w);
        view.startAnimation(x77Var);
    }

    public final Drawable E(l97 l97Var) {
        Uri uri = l97Var.f;
        if (uri != null) {
            try {
                Drawable createFromStream = Drawable.createFromStream(this.x.H.getContentResolver().openInputStream(uri), null);
                if (createFromStream != null) {
                    return createFromStream;
                }
            } catch (IOException e) {
                Log.w("MediaRouteCtrlDialog", "Failed to load " + uri, e);
            }
        }
        int i = l97Var.n;
        if (i != 1) {
            if (i != 2) {
                if (l97Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        b97 b97Var;
        z87 z87Var = this.x;
        ArrayList arrayList = z87Var.y;
        arrayList.clear();
        ArrayList arrayList2 = z87Var.w;
        ArrayList arrayList3 = new ArrayList();
        k97 k97Var = z87Var.r.a;
        n97.b();
        for (l97 l97Var : DesugarCollections.unmodifiableList(k97Var.b)) {
            bl3 b = z87Var.r.b(l97Var);
            if (b != null && (b97Var = (b97) b.b) != null && b97Var.d) {
                arrayList3.add(l97Var);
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
        z87 z87Var = this.x;
        ArrayList arrayList2 = z87Var.x;
        Context context = z87Var.H;
        ArrayList arrayList3 = z87Var.w;
        this.r = new v87(z87Var.r, 1);
        ArrayList arrayList4 = z87Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new v87((l97) obj, 3));
            }
        } else {
            arrayList.add(new v87(z87Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                l97 l97Var = (l97) obj2;
                if (!arrayList4.contains(l97Var)) {
                    if (!z2) {
                        z87Var.r.getClass();
                        c97 a = l97.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new v87(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new v87(l97Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                l97 l97Var2 = (l97) obj3;
                l97 l97Var3 = z87Var.r;
                if (l97Var3 != l97Var2) {
                    if (!z) {
                        l97Var3.getClass();
                        c97 a2 = l97.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new v87(str, 2));
                        z = true;
                    }
                    arrayList.add(new v87(l97Var2, 4));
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
        v87 v87Var;
        if (i == 0) {
            v87Var = this.r;
        } else {
            v87Var = (v87) this.c.get(i - 1);
        }
        return v87Var.b;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        v87 v87Var;
        v87 v87Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        bl3 b;
        b97 b97Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            v87Var = this.r;
        } else {
            v87Var = (v87) arrayList.get(i - 1);
        }
        byte b2 = v87Var.b;
        boolean z3 = true;
        if (i == 0) {
            v87Var2 = this.r;
        } else {
            v87Var2 = (v87) arrayList.get(i - 1);
        }
        z87 z87Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        s87 s87Var = (s87) pp9Var;
                        View view = s87Var.v;
                        l97 l97Var = (l97) v87Var2.a;
                        s87Var.A = l97Var;
                        ImageView imageView = s87Var.w;
                        imageView.setVisibility(0);
                        s87Var.x.setVisibility(4);
                        x87 x87Var = s87Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(x87Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == l97Var) {
                            f3 = s87Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new h6(s87Var, (byte) 11));
                        imageView.setImageDrawable(x87Var.E(l97Var));
                        s87Var.y.setText(l97Var.d);
                        return;
                    }
                    dld.a();
                    return;
                }
                z87Var.P.put(((l97) v87Var2.a).c, (r87) pp9Var);
                w87 w87Var = (w87) pp9Var;
                float f4 = w87Var.F;
                h6 h6Var = w87Var.H;
                ImageView imageView2 = w87Var.A;
                View view2 = w87Var.z;
                CheckBox checkBox = w87Var.E;
                l97 l97Var2 = (l97) v87Var2.a;
                x87 x87Var2 = w87Var.I;
                z87 z87Var2 = x87Var2.x;
                if (l97Var2 == z87Var2.r && DesugarCollections.unmodifiableList(l97Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(l97Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        l97 l97Var3 = (l97) it.next();
                        if (!z87Var2.w.contains(l97Var3)) {
                            l97Var2 = l97Var3;
                            break;
                        }
                    }
                }
                w87Var.t(l97Var2);
                imageView2.setImageDrawable(x87Var2.E(l97Var2));
                w87Var.C.setText(l97Var2.d);
                checkBox.setVisibility(0);
                boolean v = w87Var.v(l97Var2);
                if (z87Var2.y.contains(l97Var2) || ((w87Var.v(l97Var2) && DesugarCollections.unmodifiableList(z87Var2.r.v).size() < 2) || (w87Var.v(l97Var2) && ((b = z87Var2.r.b(l97Var2)) == null || ((b97Var = (b97) b.b) != null && !b97Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                w87Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = w87Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = w87Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(h6Var);
                checkBox.setOnClickListener(h6Var);
                RelativeLayout relativeLayout = w87Var.D;
                if (v && !w87Var.v.e()) {
                    i2 = w87Var.G;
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
            ((u87) pp9Var).v.setText(v87Var2.a.toString());
            return;
        }
        z87Var.P.put(((l97) v87Var2.a).c, (r87) pp9Var);
        t87 t87Var = (t87) pp9Var;
        View view3 = t87Var.a;
        z87 z87Var3 = t87Var.B.x;
        if (z87Var3.m0 && DesugarCollections.unmodifiableList(z87Var3.r.v).size() > 1) {
            i2 = t87Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        l97 l97Var4 = (l97) v87Var2.a;
        t87Var.t(l97Var4);
        t87Var.z.setText(l97Var4.d);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new s87(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    dld.a();
                    return null;
                }
                return new w87(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new u87(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new t87(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
