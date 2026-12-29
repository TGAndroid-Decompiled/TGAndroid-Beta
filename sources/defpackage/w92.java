package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class w92 extends Drawable {
    public final boolean a;
    public View b;
    public int c = 255;
    public final float d;
    public final tm e;
    public final bp7 f;
    public final m4d g;
    public boolean h;
    public boolean i;
    public final ArrayList j;

    public w92(m4d m4dVar, boolean z, boolean z2) {
        n4d n4dVar;
        String k;
        n4d n4dVar2;
        tm tmVar = new tm(this, (byte) 2);
        this.e = tmVar;
        this.j = new ArrayList();
        tmVar.N0 = true;
        boolean z3 = m4dVar.pattern;
        this.g = m4dVar;
        this.a = z;
        if (z && ((m4dVar.document != null || m4dVar.uploadingImage != null) && !z3 && (n4dVar2 = m4dVar.settings) != null)) {
            this.d = mvh.a(n4dVar2.intensity / 100.0f, 0.0f, 1.0f);
        }
        if ((z3 || m4dVar.document == null) && (n4dVar = m4dVar.settings) != null && n4dVar.background_color != 0) {
            bp7 bp7Var = new bp7();
            this.f = bp7Var;
            n4d n4dVar3 = m4dVar.settings;
            bp7Var.q(true, n4dVar3.background_color, n4dVar3.second_background_color, n4dVar3.third_background_color, n4dVar3.fourth_background_color);
            if (m4dVar.document != null) {
                y24.p(t9f.w0, m4dVar.id, m4dVar, new ox1(this, m4dVar, (byte) 8));
                return;
            }
            return;
        }
        Point point = nm.q;
        int min = Math.min(point.x, point.y);
        int max = Math.max(point.x, point.y);
        if (z2) {
            k = "150_150_wallpaper";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / nm.p));
            sb.append("_");
            k = mob.k(sb, (int) (max / nm.p), "_wallpaper");
        }
        StringBuilder sb2 = new StringBuilder(k + m4dVar.id);
        sb2.append(e(m4dVar.settings));
        String sb3 = sb2.toString();
        Drawable b = b(m4dVar);
        String str = m4dVar.uploadingImage;
        if (str != null) {
            tmVar.b0(au5.g(str), sb3, b, null, m4dVar, 1);
            return;
        }
        TLRPC.Document document = m4dVar.document;
        if (document != null) {
            tmVar.b0(au5.b(document), sb3, b, null, m4dVar, 1);
        } else {
            tmVar.e0(b);
        }
    }

    public static BitmapDrawable a(Drawable drawable) {
        Bitmap createBitmap = Bitmap.createBitmap(20, 20, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, 20, 20);
        drawable.draw(canvas);
        return new BitmapDrawable(createBitmap);
    }

    public static Drawable b(m4d m4dVar) {
        BitmapDrawable a;
        Drawable drawable = m4dVar.thumbDrawable;
        if (drawable != null) {
            return drawable;
        }
        if (m4dVar.stripedThumb != null) {
            return new BitmapDrawable(m4dVar.stripedThumb);
        }
        if (m4dVar.pattern && m4dVar.settings == null) {
            return new ColorDrawable(-16777216);
        }
        int i = 0;
        if (m4dVar.document != null) {
            a = null;
            while (i < m4dVar.document.thumbs.size()) {
                if (m4dVar.document.thumbs.get(i) instanceof TLRPC.TL_photoStrippedSize) {
                    a = new BitmapDrawable(zt5.B("b", m4dVar.document.thumbs.get(i).bytes));
                }
                i++;
            }
        } else {
            n4d n4dVar = m4dVar.settings;
            if (n4dVar != null && n4dVar.intensity >= 0) {
                if (n4dVar.second_background_color == 0) {
                    a = a(new ColorDrawable(so2.p(m4dVar.settings.background_color, 255)));
                } else {
                    int i2 = n4dVar.third_background_color;
                    int i3 = n4dVar.background_color;
                    if (i2 == 0) {
                        a = a(new GradientDrawable(wf0.c(m4dVar.settings.rotation), new int[]{so2.p(i3, 255), so2.p(m4dVar.settings.second_background_color, 255)}));
                    } else {
                        int p = so2.p(i3, 255);
                        int p2 = so2.p(m4dVar.settings.second_background_color, 255);
                        int p3 = so2.p(m4dVar.settings.third_background_color, 255);
                        int i4 = m4dVar.settings.fourth_background_color;
                        if (i4 != 0) {
                            i = so2.p(i4, 255);
                        }
                        int i5 = i;
                        bp7 bp7Var = new bp7();
                        bp7Var.q(true, p, p2, p3, i5);
                        a = new BitmapDrawable(bp7Var.h);
                    }
                }
            } else {
                a = a(new ColorDrawable(-16777216));
            }
        }
        m4dVar.thumbDrawable = a;
        return a;
    }

    public static w92 d(Drawable drawable, m4d m4dVar, boolean z) {
        n4d n4dVar;
        n4d n4dVar2;
        if (drawable instanceof w92) {
            w92 w92Var = (w92) drawable;
            boolean z2 = w92Var.a;
            m4d m4dVar2 = w92Var.g;
            String str = m4dVar.uploadingImage;
            if (str == null ? !(m4dVar.id != m4dVar2.id || !TextUtils.equals(e(m4dVar.settings), e(m4dVar2.settings)) || (m4dVar.document != null && !m4dVar.pattern && (n4dVar = m4dVar.settings) != null && n4dVar.intensity > 0 && z2 != z)) : !(!str.equals(m4dVar2.uploadingImage) || ((n4dVar2 = m4dVar.settings) != null && m4dVar2.settings != null && n4dVar2.intensity > 0 && z2 != z))) {
                return w92Var;
            }
        }
        return new w92(m4dVar, z, false);
    }

    public static String e(n4d n4dVar) {
        if (n4dVar == null) {
            return "";
        }
        return String.valueOf(Objects.hash(Boolean.valueOf(n4dVar.blur), Boolean.valueOf(n4dVar.motion), Integer.valueOf(n4dVar.intensity), Integer.valueOf(n4dVar.background_color), Integer.valueOf(n4dVar.second_background_color), Integer.valueOf(n4dVar.third_background_color), Integer.valueOf(n4dVar.fourth_background_color)));
    }

    public final Drawable c(boolean z) {
        Drawable drawable;
        bp7 bp7Var = this.f;
        if (bp7Var != null) {
            return bp7Var;
        }
        tm tmVar = this.e;
        if (z && (drawable = tmVar.q0) != null) {
            return drawable;
        }
        Drawable drawable2 = tmVar.e0;
        if (drawable2 != null) {
            return drawable2;
        }
        if (tmVar.s() != null) {
            return tmVar.s();
        }
        return tmVar.q0;
    }

    @Override
    public final void draw(Canvas canvas) {
        bp7 bp7Var = this.f;
        if (bp7Var != null) {
            bp7Var.setBounds(getBounds());
            bp7Var.x = this.c;
            bp7Var.draw(canvas);
            return;
        }
        tm tmVar = this.e;
        boolean B = tmVar.B();
        float f = this.d;
        boolean z = true;
        if (B && tmVar.l1 == 1.0f) {
            if (!this.h) {
                this.h = true;
                tmVar.r1 = new PorterDuffColorFilter(so2.p(-16777216, (int) (f * 255.0f)), PorterDuff.Mode.DARKEN);
            }
            z = false;
        }
        tmVar.h0(getBounds());
        tmVar.setAlpha(this.c / 255.0f);
        tmVar.g(canvas);
        if (z && f != 0.0f) {
            canvas.drawColor(so2.p(-16777216, (int) (f * 255.0f)));
        }
    }

    public final void f(View view) {
        ArrayList arrayList = this.j;
        if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
        int size = arrayList.size();
        tm tmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            tmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            tmVar.J();
        }
        bp7 bp7Var = this.f;
        if (bp7Var != null) {
            bp7Var.m();
        }
    }

    public final void g(View view) {
        ArrayList arrayList = this.j;
        arrayList.remove(view);
        int size = arrayList.size();
        tm tmVar = this.e;
        if (size > 0 && !this.i) {
            this.i = true;
            tmVar.H();
        } else if (arrayList.size() <= 0 && this.i) {
            this.i = false;
            tmVar.J();
        }
        bp7 bp7Var = this.f;
        if (bp7Var != null) {
            bp7Var.n();
        }
    }

    @Override
    public final int getOpacity() {
        return 0;
    }

    @Override
    public final void setAlpha(int i) {
        if (this.c != i) {
            this.c = i;
            invalidateSelf();
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
