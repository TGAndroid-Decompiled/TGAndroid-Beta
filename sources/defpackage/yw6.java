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
public final class yw6 extends r99 {
    public final ArrayList c = new ArrayList();
    public final LayoutInflater d;
    public final Drawable e;
    public final Drawable f;
    public final Drawable h;
    public final Drawable n;
    public ww6 r;
    public final int s;
    public final AccelerateDecelerateInterpolator w;
    public final ax6 x;

    public yw6(ax6 ax6Var) {
        this.x = ax6Var;
        Context context = ax6Var.E;
        this.d = LayoutInflater.from(context);
        this.e = kwe.d(context, 2130968868);
        this.f = kwe.d(context, 2130968877);
        this.h = kwe.d(context, 2130968874);
        this.n = kwe.d(context, 2130968873);
        this.s = context.getResources().getInteger(2131361803);
        this.w = new AccelerateDecelerateInterpolator();
        G();
    }

    @Override
    public final void A(na9 na9Var) {
        this.x.M.values().remove(na9Var);
    }

    public final void D(int i, View view) {
        yv6 yv6Var = new yv6(i, view.getLayoutParams().height, view, (byte) 1);
        yv6Var.setAnimationListener(new ld(this, (byte) 2));
        yv6Var.setDuration(this.s);
        yv6Var.setInterpolator(this.w);
        view.startAnimation(yv6Var);
    }

    public final Drawable E(nx6 nx6Var) {
        Uri uri = nx6Var.f;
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
        int i = nx6Var.n;
        if (i != 1) {
            if (i != 2) {
                if (nx6Var.e()) {
                    return this.n;
                }
                return this.e;
            }
            return this.h;
        }
        return this.f;
    }

    public final void F() {
        cx6 cx6Var;
        ax6 ax6Var = this.x;
        ArrayList arrayList = ax6Var.y;
        arrayList.clear();
        ArrayList arrayList2 = ax6Var.w;
        ArrayList arrayList3 = new ArrayList();
        mx6 mx6Var = ax6Var.r.a;
        px6.b();
        for (nx6 nx6Var : DesugarCollections.unmodifiableList(mx6Var.b)) {
            e44 b = ax6Var.r.b(nx6Var);
            if (b != null && (cx6Var = (cx6) b.b) != null && cx6Var.d) {
                arrayList3.add(nx6Var);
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
        ax6 ax6Var = this.x;
        ArrayList arrayList2 = ax6Var.x;
        Context context = ax6Var.E;
        ArrayList arrayList3 = ax6Var.w;
        this.r = new ww6(ax6Var.r, 1);
        ArrayList arrayList4 = ax6Var.s;
        boolean z = false;
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList4.get(i);
                i++;
                arrayList.add(new ww6((nx6) obj, 3));
            }
        } else {
            arrayList.add(new ww6(ax6Var.r, 3));
        }
        if (!arrayList3.isEmpty()) {
            int size2 = arrayList3.size();
            boolean z2 = false;
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList3.get(i2);
                i2++;
                nx6 nx6Var = (nx6) obj2;
                if (!arrayList4.contains(nx6Var)) {
                    if (!z2) {
                        ax6Var.r.getClass();
                        dx6 a = nx6.a();
                        if (a != null) {
                            str2 = a.j();
                        } else {
                            str2 = null;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            str2 = context.getString(2131689664);
                        }
                        arrayList.add(new ww6(str2, 2));
                        z2 = true;
                    }
                    arrayList.add(new ww6(nx6Var, 3));
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                nx6 nx6Var2 = (nx6) obj3;
                nx6 nx6Var3 = ax6Var.r;
                if (nx6Var3 != nx6Var2) {
                    if (!z) {
                        nx6Var3.getClass();
                        dx6 a2 = nx6.a();
                        if (a2 != null) {
                            str = a2.k();
                        } else {
                            str = null;
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = context.getString(2131689665);
                        }
                        arrayList.add(new ww6(str, 2));
                        z = true;
                    }
                    arrayList.add(new ww6(nx6Var2, 4));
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
        ww6 ww6Var;
        if (i == 0) {
            ww6Var = this.r;
        } else {
            ww6Var = (ww6) this.c.get(i - 1);
        }
        return ww6Var.b;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        ww6 ww6Var;
        ww6 ww6Var2;
        boolean z;
        boolean z2;
        float f;
        float f2;
        e44 b;
        cx6 cx6Var;
        float f3;
        ArrayList arrayList = this.c;
        if (i == 0) {
            ww6Var = this.r;
        } else {
            ww6Var = (ww6) arrayList.get(i - 1);
        }
        byte b2 = ww6Var.b;
        boolean z3 = true;
        if (i == 0) {
            ww6Var2 = this.r;
        } else {
            ww6Var2 = (ww6) arrayList.get(i - 1);
        }
        ax6 ax6Var = this.x;
        int i2 = 0;
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 == 4) {
                        tw6 tw6Var = (tw6) na9Var;
                        View view = tw6Var.v;
                        nx6 nx6Var = (nx6) ww6Var2.a;
                        tw6Var.A = nx6Var;
                        ImageView imageView = tw6Var.w;
                        imageView.setVisibility(0);
                        tw6Var.x.setVisibility(4);
                        yw6 yw6Var = tw6Var.B;
                        List unmodifiableList = DesugarCollections.unmodifiableList(yw6Var.x.r.v);
                        if (unmodifiableList.size() == 1 && unmodifiableList.get(0) == nx6Var) {
                            f3 = tw6Var.z;
                        } else {
                            f3 = 1.0f;
                        }
                        view.setAlpha(f3);
                        view.setOnClickListener(new g6(tw6Var, (byte) 11));
                        imageView.setImageDrawable(yw6Var.E(nx6Var));
                        tw6Var.y.setText(nx6Var.d);
                        return;
                    }
                    wtb.g();
                    return;
                }
                ax6Var.M.put(((nx6) ww6Var2.a).c, (sw6) na9Var);
                xw6 xw6Var = (xw6) na9Var;
                float f4 = xw6Var.F;
                g6 g6Var = xw6Var.H;
                ImageView imageView2 = xw6Var.A;
                View view2 = xw6Var.z;
                CheckBox checkBox = xw6Var.E;
                nx6 nx6Var2 = (nx6) ww6Var2.a;
                yw6 yw6Var2 = xw6Var.I;
                ax6 ax6Var2 = yw6Var2.x;
                if (nx6Var2 == ax6Var2.r && DesugarCollections.unmodifiableList(nx6Var2.v).size() > 0) {
                    Iterator it = DesugarCollections.unmodifiableList(nx6Var2.v).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        nx6 nx6Var3 = (nx6) it.next();
                        if (!ax6Var2.w.contains(nx6Var3)) {
                            nx6Var2 = nx6Var3;
                            break;
                        }
                    }
                }
                xw6Var.t(nx6Var2);
                imageView2.setImageDrawable(yw6Var2.E(nx6Var2));
                xw6Var.C.setText(nx6Var2.d);
                checkBox.setVisibility(0);
                boolean v = xw6Var.v(nx6Var2);
                if (ax6Var2.y.contains(nx6Var2) || ((xw6Var.v(nx6Var2) && DesugarCollections.unmodifiableList(ax6Var2.r.v).size() < 2) || (xw6Var.v(nx6Var2) && ((b = ax6Var2.r.b(nx6Var2)) == null || ((cx6Var = (cx6) b.b) != null && !cx6Var.c))))) {
                    z = false;
                } else {
                    z = true;
                }
                checkBox.setChecked(v);
                xw6Var.B.setVisibility(4);
                imageView2.setVisibility(0);
                view2.setEnabled(z);
                checkBox.setEnabled(z);
                ImageButton imageButton = xw6Var.w;
                if (!z && !v) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                imageButton.setEnabled(z2);
                MediaRouteVolumeSlider mediaRouteVolumeSlider = xw6Var.x;
                if (!z && !v) {
                    z3 = false;
                }
                mediaRouteVolumeSlider.setEnabled(z3);
                view2.setOnClickListener(g6Var);
                checkBox.setOnClickListener(g6Var);
                RelativeLayout relativeLayout = xw6Var.D;
                if (v && !xw6Var.v.e()) {
                    i2 = xw6Var.G;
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
            ((vw6) na9Var).v.setText(ww6Var2.a.toString());
            return;
        }
        ax6Var.M.put(((nx6) ww6Var2.a).c, (sw6) na9Var);
        uw6 uw6Var = (uw6) na9Var;
        View view3 = uw6Var.a;
        ax6 ax6Var3 = uw6Var.B.x;
        if (ax6Var3.j0 && DesugarCollections.unmodifiableList(ax6Var3.r.v).size() > 1) {
            i2 = uw6Var.A;
        }
        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
        layoutParams2.height = i2;
        view3.setLayoutParams(layoutParams2);
        nx6 nx6Var4 = (nx6) ww6Var2.a;
        uw6Var.t(nx6Var4);
        uw6Var.z.setText(nx6Var4.d);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflater = this.d;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return new tw6(this, layoutInflater.inflate(2131492923, viewGroup, false));
                    }
                    wtb.g();
                    return null;
                }
                return new xw6(this, layoutInflater.inflate(2131492927, viewGroup, false));
            }
            return new vw6(layoutInflater.inflate(2131492925, viewGroup, false));
        }
        return new uw6(this, layoutInflater.inflate(2131492924, viewGroup, false));
    }
}
