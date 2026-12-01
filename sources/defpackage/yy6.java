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
public final class yy6 extends bc9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public wy6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final az6 x;

    public yy6(az6 az6Var) {
        this.x = az6Var;
        Context context = az6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = kze.d(context, 2130968868);
        this.f = kze.d(context, 2130968877);
        this.h = kze.d(context, 2130968874);
        this.n = kze.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(yc9 yc9Var) {
        this.x.M.values().remove(yc9Var);
    }

    public final void D(int i, View view) {
        yx6 yx6Var = new yx6(i, view.getLayoutParams().height, view, (byte) 1);
        yx6Var.setAnimationListener(new ld(this, (byte) 2));
        yx6Var.setDuration(this.s);
        yx6Var.setInterpolator(this.w);
        view.startAnimation(yx6Var);
    }

    public final Drawable E(nz6 nz6Var) {
        Uri uri = nz6Var.f;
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
        int i = nz6Var.n;
        if (i != 1) {
            if (i != 2) {
                if (nz6Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        cz6 cz6Var;
        az6 az6Var = this.x;
        ArrayList arrayList = az6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = az6Var.w;
        ArrayList arrayList3 = new ArrayList();
        mz6 mz6Var = az6Var.r.a;
        pz6.b();
        for (nz6 nz6Var : DesugarCollections.unmodifiableList(mz6Var.b)) {
            tq3 b = az6Var.r.b(nz6Var);
            if (b != null && (cz6Var = (cz6) b.a) != null && cz6Var.d) {
                arrayList3.add(nz6Var);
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
        az6 az6Var = this.x;
        ArrayList arrayList2 = az6Var.x;
        Context context = az6Var.E;
        ArrayList arrayList3 = az6Var.w;
        this.r = new wy6(az6Var.r, 1);
        ArrayList arrayList4 = az6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new wy6((nz6) obj, 3));
            }
        } else {
            arrayList.add(new wy6(az6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                nz6 nz6Var = (nz6) obj2;
                if (!arrayList4.contains(nz6Var)) {
                    if (!z2) {
                        az6Var.r.getClass();
                        dz6 a = nz6.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new wy6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new wy6(nz6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                nz6 nz6Var2 = (nz6) obj3;
                nz6 nz6Var3 = az6Var.r;
                if (nz6Var3 != nz6Var2) {
                    if (!z) {
                        nz6Var3.getClass();
                        dz6 a2 = nz6.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new wy6(str, 2));
                        z = true;
                    }
                    arrayList.add(new wy6(nz6Var2, 4));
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
        wy6 wy6Var;
        if (i == 0) {
            wy6Var = this.r;
        } else {
            wy6Var = (wy6) this.c.get(i - 1);
        }
        return wy6Var.b;
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        wy6 wy6Var;
        wy6 wy6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        tq3 b;
        cz6 cz6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            wy6Var = this.r;
        } else {
            wy6Var = (wy6) arrayList.get(i - 1);
        }
        byte b2 = wy6Var.b;
        boolean z3 = true;
        if (i == 0) {
            wy6Var2 = this.r;
        } else {
            wy6Var2 = (wy6) arrayList.get(i - 1);
        }
        az6 az6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        ty6 ty6Var = (ty6) yc9Var;
                        View view = ty6Var.v;
                        nz6 nz6Var = (nz6) wy6Var2.a;
                        ty6Var.A = nz6Var;
                        ImageView imageView = ty6Var.w;
                        imageView.setVisibility(0);
                        ty6Var.x.setVisibility(4);
                        yy6 yy6Var = ty6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(yy6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == nz6Var) {
                            f3 = ty6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(ty6Var, (byte) 11));
                        imageView.setImageDrawable(yy6Var.E(nz6Var));
                        ty6Var.y.setText(nz6Var.d);
                        return;
                    }
                    qmb.c();
                    return;
                }
                az6Var.M.put(((nz6) wy6Var2.a).c, (sy6) yc9Var);
                xy6 xy6Var = (xy6) yc9Var;
                float f4 = xy6Var.F;
                g6 g6Var = xy6Var.H;
                ImageView imageView2 = xy6Var.A;
                View view2 = xy6Var.z;
                CheckBox checkBox = xy6Var.E;
                nz6 nz6Var2 = (nz6) wy6Var2.a;
                yy6 yy6Var2 = xy6Var.I;
                az6 az6Var2 = yy6Var2.x;
                if (nz6Var2 == az6Var2.r && DesugarCollections.unmodifiableList(nz6Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(nz6Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        nz6 nz6Var3 = (nz6) it.next();
                        if (!az6Var2.w.contains(nz6Var3)) {
                            nz6Var2 = nz6Var3;
                            break;
                        }
                    }
                }
                xy6Var.t(nz6Var2);
                imageView2.setImageDrawable(yy6Var2.E(nz6Var2));
                xy6Var.C.setText(nz6Var2.d);
                checkBox.setVisibility(0);
                boolean v = xy6Var.v(nz6Var2);
                if (az6Var2.y.contains(nz6Var2) || ((xy6Var.v(nz6Var2) && DesugarCollections.unmodifiableList(az6Var2.r.v).size() < 2) || (xy6Var.v(nz6Var2) && ((b = az6Var2.r.b(nz6Var2)) == null || ((cz6Var = (cz6) b.a) != null && !cz6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                xy6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = xy6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = xy6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = xy6Var.D;
                if (v && !xy6Var.v.e()) {
                    i2 = xy6Var.G;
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
            ((vy6) yc9Var).v.setText(wy6Var2.a.toString());
            return;
        }
        az6Var.M.put(((nz6) wy6Var2.a).c, (sy6) yc9Var);
        uy6 uy6Var = (uy6) yc9Var;
        View view3 = uy6Var.a;
        az6 az6Var3 = uy6Var.B.x;
        if (az6Var3.j0 && DesugarCollections.unmodifiableList(az6Var3.r.v).size() > 1) {
            i2 = uy6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        nz6 nz6Var4 = (nz6) wy6Var2.a;
        uy6Var.t(nz6Var4);
        uy6Var.z.setText(nz6Var4.d);
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new ty6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    qmb.c();
                    return null;
                }
                return new xy6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new vy6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new uy6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
