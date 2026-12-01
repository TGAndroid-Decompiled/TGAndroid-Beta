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
public final class xy6 extends yb9 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public vy6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final zy6 x;

    public xy6(zy6 zy6Var) {
        this.x = zy6Var;
        Context context = zy6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = hze.d(context, 2130968868);
        this.f = hze.d(context, 2130968877);
        this.h = hze.d(context, 2130968874);
        this.n = hze.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(vc9 vc9Var) {
        this.x.M.values().remove(vc9Var);
    }

    public final void D(int i, View view) {
        xx6 xx6Var = new xx6(i, view.getLayoutParams().height, view, (byte) 1);
        xx6Var.setAnimationListener(new ld(this, (byte) 2));
        xx6Var.setDuration(this.s);
        xx6Var.setInterpolator(this.w);
        view.startAnimation(xx6Var);
    }

    public final Drawable E(mz6 mz6Var) {
        Uri uri = mz6Var.f;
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
        int i = mz6Var.n;
        if (i != 1) {
            if (i != 2) {
                if (mz6Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        bz6 bz6Var;
        zy6 zy6Var = this.x;
        ArrayList arrayList = zy6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = zy6Var.w;
        ArrayList arrayList3 = new ArrayList();
        lz6 lz6Var = zy6Var.r.a;
        oz6.b();
        for (mz6 mz6Var : DesugarCollections.unmodifiableList(lz6Var.b)) {
            sq3 b = zy6Var.r.b(mz6Var);
            if (b != null && (bz6Var = (bz6) b.a) != null && bz6Var.d) {
                arrayList3.add(mz6Var);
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
        zy6 zy6Var = this.x;
        ArrayList arrayList2 = zy6Var.x;
        Context context = zy6Var.E;
        ArrayList arrayList3 = zy6Var.w;
        this.r = new vy6(zy6Var.r, 1);
        ArrayList arrayList4 = zy6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new vy6((mz6) obj, 3));
            }
        } else {
            arrayList.add(new vy6(zy6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                mz6 mz6Var = (mz6) obj2;
                if (!arrayList4.contains(mz6Var)) {
                    if (!z2) {
                        zy6Var.r.getClass();
                        cz6 a = mz6.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new vy6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new vy6(mz6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                mz6 mz6Var2 = (mz6) obj3;
                mz6 mz6Var3 = zy6Var.r;
                if (mz6Var3 != mz6Var2) {
                    if (!z) {
                        mz6Var3.getClass();
                        cz6 a2 = mz6.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new vy6(str, 2));
                        z = true;
                    }
                    arrayList.add(new vy6(mz6Var2, 4));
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
        vy6 vy6Var;
        if (i == 0) {
            vy6Var = this.r;
        } else {
            vy6Var = (vy6) this.c.get(i - 1);
        }
        return vy6Var.b;
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        vy6 vy6Var;
        vy6 vy6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        sq3 b;
        bz6 bz6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            vy6Var = this.r;
        } else {
            vy6Var = (vy6) arrayList.get(i - 1);
        }
        byte b2 = vy6Var.b;
        boolean z3 = true;
        if (i == 0) {
            vy6Var2 = this.r;
        } else {
            vy6Var2 = (vy6) arrayList.get(i - 1);
        }
        zy6 zy6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        sy6 sy6Var = (sy6) vc9Var;
                        View view = sy6Var.v;
                        mz6 mz6Var = (mz6) vy6Var2.a;
                        sy6Var.A = mz6Var;
                        ImageView imageView = sy6Var.w;
                        imageView.setVisibility(0);
                        sy6Var.x.setVisibility(4);
                        xy6 xy6Var = sy6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(xy6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == mz6Var) {
                            f3 = sy6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(sy6Var, (byte) 11));
                        imageView.setImageDrawable(xy6Var.E(mz6Var));
                        sy6Var.y.setText(mz6Var.d);
                        return;
                    }
                    nmb.c();
                    return;
                }
                zy6Var.M.put(((mz6) vy6Var2.a).c, (ry6) vc9Var);
                wy6 wy6Var = (wy6) vc9Var;
                float f4 = wy6Var.F;
                g6 g6Var = wy6Var.H;
                ImageView imageView2 = wy6Var.A;
                View view2 = wy6Var.z;
                CheckBox checkBox = wy6Var.E;
                mz6 mz6Var2 = (mz6) vy6Var2.a;
                xy6 xy6Var2 = wy6Var.I;
                zy6 zy6Var2 = xy6Var2.x;
                if (mz6Var2 == zy6Var2.r && DesugarCollections.unmodifiableList(mz6Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(mz6Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        mz6 mz6Var3 = (mz6) it.next();
                        if (!zy6Var2.w.contains(mz6Var3)) {
                            mz6Var2 = mz6Var3;
                            break;
                        }
                    }
                }
                wy6Var.t(mz6Var2);
                imageView2.setImageDrawable(xy6Var2.E(mz6Var2));
                wy6Var.C.setText(mz6Var2.d);
                checkBox.setVisibility(0);
                boolean v = wy6Var.v(mz6Var2);
                if (zy6Var2.y.contains(mz6Var2) || ((wy6Var.v(mz6Var2) && DesugarCollections.unmodifiableList(zy6Var2.r.v).size() < 2) || (wy6Var.v(mz6Var2) && ((b = zy6Var2.r.b(mz6Var2)) == null || ((bz6Var = (bz6) b.a) != null && !bz6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                wy6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = wy6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = wy6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = wy6Var.D;
                if (v && !wy6Var.v.e()) {
                    i2 = wy6Var.G;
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
            ((uy6) vc9Var).v.setText(vy6Var2.a.toString());
            return;
        }
        zy6Var.M.put(((mz6) vy6Var2.a).c, (ry6) vc9Var);
        ty6 ty6Var = (ty6) vc9Var;
        View view3 = ty6Var.a;
        zy6 zy6Var3 = ty6Var.B.x;
        if (zy6Var3.j0 && DesugarCollections.unmodifiableList(zy6Var3.r.v).size() > 1) {
            i2 = ty6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        mz6 mz6Var4 = (mz6) vy6Var2.a;
        ty6Var.t(mz6Var4);
        ty6Var.z.setText(mz6Var4.d);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new sy6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    nmb.c();
                    return null;
                }
                return new wy6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new uy6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new ty6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
