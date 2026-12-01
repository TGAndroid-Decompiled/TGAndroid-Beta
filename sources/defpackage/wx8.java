package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.RadialProgress2;
public class wx8 extends jj2 implements jr7 {
    public final a A0;
    public boolean B0;
    public boolean C0;
    public final tb9 D0;
    public final vx8 E0;
    public long F0;
    public TLRPC.ChatFull G0;
    public final sx8 H0;
    public boolean I0;
    public boolean J0;
    public final boolean K0;
    public jq5 L0;
    public final int M0;
    Path N0;
    public final RectF O0;
    public final float[] P0;
    public jq5 Q0;
    public jq5 R0;
    public mic S0;
    public of7 T0;
    public final ArrayList U0;
    public final ArrayList V0;
    public final ArrayList W0;
    public final ArrayList X0;
    public final ArrayList Y0;
    public final ArrayList Z0;
    public final ArrayList a1;
    public final ArrayList b1;
    public final ArrayList c1;
    public int d1;
    public final SparseArray e1;
    public boolean f1;
    public boolean g1;
    public boolean h1;
    public ri8 i1;
    public boolean j1;
    public int k1;
    public int l1;
    public int m1;
    public int n1;
    public int o1;
    public int p1;
    public ox8 q1;
    public jq5 r1;
    public jq5 s1;
    public final PointF y0;
    public final int z0;

    public wx8(Context context, long j, a aVar, ru8 ru8Var, av8 av8Var, sx8 sx8Var, ox8 ox8Var) {
        super(context);
        int i;
        this.y0 = new PointF();
        this.B0 = true;
        this.C0 = true;
        int i2 = bgc.t0;
        this.M0 = i2;
        this.N0 = new Path();
        this.O0 = new RectF();
        this.P0 = new float[8];
        this.U0 = new ArrayList();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new SparseArray();
        this.f1 = true;
        this.k1 = -1;
        this.l1 = -1;
        this.q1 = ox8Var;
        if (ox8Var == null) {
            i = 0;
        } else {
            i = ox8Var.n;
        }
        setPadding(0, 0, 0, i);
        if (ox8Var != null) {
            ox8Var.setView(this);
        }
        setVisibility(8);
        setOverScrollMode(2);
        setOffscreenPageLimit(2);
        this.K0 = true;
        this.F0 = j;
        this.D0 = ru8Var;
        this.A0 = aVar;
        vx8 vx8Var = new vx8(this, getContext(), av8Var);
        this.E0 = vx8Var;
        setAdapter((ij2) vx8Var);
        this.z0 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.H0 = sx8Var;
        b(new qx8((bv8) this));
        nr7.f(i2).b(this, nr7.b0);
        nr7.f(i2).b(this, nr7.Y1);
        nr7.f(i2).b(this, nr7.X1);
        nr7.f(i2).b(this, nr7.c0);
        nr7.f(i2).b(this, nr7.f3);
        of7 U0 = fg7.s1(i2).U0(j);
        this.T0 = U0;
        U0.h.getMessagesStorage().a.c(new mf7(U0, (byte) 0));
    }

    public final void A(jq5 jq5Var, jq5 jq5Var2) {
        this.Q0 = jq5Var;
        this.V0.add(0, null);
        this.U0.add(0, null);
        this.Y0.add(0, jq5Var);
        this.Z0.add(0, jq5Var2);
        this.a1.add(0, null);
        this.X0.add(0, null);
        this.W0.add(0, null);
        this.b1.add(0, -1);
        this.c1.add(0, Float.valueOf(0.0f));
        this.E0.g();
        L();
        this.r1 = jq5Var;
        this.s1 = jq5Var2;
    }

    public final void B(float f, int i) {
        float f2;
        int i2 = this.k1;
        float f3 = 0.0f;
        if (i2 >= 0 || this.l1 >= 0) {
            if (i2 < 0) {
                i2 = this.l1;
            }
            int k = this.E0.k(i);
            if (this.j1) {
                k--;
            }
            if (k == i2) {
                f2 = 1.0f - f;
            } else if (getRealCount() > 0 && (k - 1) % getRealCount() == i2) {
                f2 = (1.0f - f) - 1.0f;
            } else if (getRealCount() > 0 && (k + 1) % getRealCount() == i2) {
                f2 = (1.0f - f) + 1.0f;
            } else {
                f2 = 0.0f;
            }
            if (f2 > 1.0f) {
                f2 = 2.0f - f2;
            }
            f3 = Utilities.i(f2, 1.0f, 0.0f);
        }
        setCustomAvatarProgress(f3);
    }

    public final jq5 C(jq5 jq5Var, jq5 jq5Var2) {
        ArrayList arrayList;
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated;
        if (jq5Var == null) {
            return null;
        }
        for (int i = 0; i < 2; i++) {
            if (i == 0) {
                arrayList = this.Z0;
            } else {
                arrayList = this.Y0;
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                jq5 jq5Var3 = (jq5) arrayList.get(i2);
                if (jq5Var3 != null && (tL_fileLocationToBeDeprecated = jq5Var3.f) != null) {
                    int i3 = jq5Var3.a;
                    if (i3 == jq5Var.a) {
                        int i4 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated2 = jq5Var.f;
                        if (i4 == tL_fileLocationToBeDeprecated2.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated2.volume_id) {
                            return (jq5) this.X0.get(i2);
                        }
                    }
                    if (i3 == jq5Var2.a) {
                        int i5 = tL_fileLocationToBeDeprecated.local_id;
                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated3 = jq5Var2.f;
                        if (i5 == tL_fileLocationToBeDeprecated3.local_id && tL_fileLocationToBeDeprecated.volume_id == tL_fileLocationToBeDeprecated3.volume_id) {
                            return (jq5) this.X0.get(i2);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    public final jq5 D(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Y0;
            if (i < arrayList.size()) {
                jq5 jq5Var = (jq5) this.X0.get(i);
                if (jq5Var != null) {
                    return jq5Var;
                }
                return (jq5) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final View E(int i) {
        vx8 vx8Var = this.E0;
        if (vx8Var != null) {
            ArrayList arrayList = vx8Var.c;
            if (arrayList.size() > i && i >= 0) {
                tx8 tx8Var = (tx8) arrayList.get(i);
                ux8 ux8Var = tx8Var.b;
                if (ux8Var == null) {
                    return tx8Var.c;
                }
                return ux8Var;
            }
            return null;
        }
        return null;
    }

    public final TLRPC.Photo F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.W0;
            if (i < arrayList.size()) {
                return (TLRPC.Photo) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final jq5 G(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Y0;
            if (i < arrayList.size()) {
                return (jq5) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean H(mic micVar, jq5 jq5Var, jq5 jq5Var2, boolean z) {
        of7 of7Var;
        int i;
        of7 of7Var2;
        int i2 = 0;
        if (jq5Var != null && jq5Var2 != null && this.d1 == 0) {
            jq5 jq5Var3 = this.Q0;
            ArrayList arrayList = this.Y0;
            if (jq5Var3 == null || jq5Var3.f.local_id != jq5Var.f.local_id) {
                boolean isEmpty = arrayList.isEmpty();
                vx8 vx8Var = this.E0;
                if (!isEmpty) {
                    this.Q0 = jq5Var;
                    if (z && (of7Var2 = this.T0) != null) {
                        of7Var2.f();
                        of7 of7Var3 = this.T0;
                        int currentItem = getCurrentItem();
                        if (vx8Var != null) {
                            i2 = vx8Var.j();
                        }
                        of7Var3.b(currentItem - i2, true);
                    }
                    return true;
                } else if (z && (of7Var = this.T0) != null) {
                    of7Var.f();
                    of7 of7Var4 = this.T0;
                    int currentItem2 = getCurrentItem();
                    if (vx8Var != null) {
                        i = vx8Var.j();
                    } else {
                        i = 0;
                    }
                    of7Var4.b(currentItem2 - i, true);
                }
            }
            if (arrayList.isEmpty()) {
                this.Q0 = jq5Var;
                this.R0 = jq5Var2;
                this.S0 = micVar;
                this.V0.add(null);
                this.U0.add(null);
                arrayList.add(jq5Var);
                this.Z0.add(jq5Var2);
                this.a1.add(micVar);
                this.X0.add(null);
                this.W0.add(null);
                this.b1.add(-1);
                this.c1.add(null);
                getAdapter().g();
                L();
                return true;
            }
        }
        return false;
    }

    public final boolean I() {
        int realPosition = getRealPosition();
        if (this.j1) {
            if (realPosition != 0) {
                realPosition--;
            } else {
                return false;
            }
        }
        if (realPosition >= 0) {
            ArrayList arrayList = this.X0;
            if (realPosition < arrayList.size() && arrayList.get(realPosition) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean J() {
        int realPosition;
        ne0 currentItemView;
        if (this.j1) {
            realPosition = getRealPosition() - 1;
        } else {
            realPosition = getRealPosition();
        }
        if (this.X0.get(realPosition) != null && (currentItemView = getCurrentItemView()) != null) {
            km m = currentItemView.getImageReceiver().m();
            if (m == null || !m.s()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void K() {
        this.q1 = null;
        int i = this.M0;
        nr7.f(i).n(this, nr7.b0);
        nr7.f(i).n(this, nr7.Y1);
        nr7 f = nr7.f(i);
        int i2 = nr7.X1;
        f.n(this, i2);
        nr7.f(i).n(this, i2);
        nr7.f(i).n(this, nr7.c0);
        nr7.f(i).n(this, nr7.f3);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof ne0) {
                ne0 ne0Var = (ne0) childAt;
                if (ne0Var.getImageReceiver().n0 != null) {
                    Drawable t = ne0Var.getImageReceiver().t();
                    if (t instanceof km) {
                        ((km) t).w(ne0Var);
                    }
                }
            }
        }
    }

    public final void L() {
        x(this.E0.j(), false);
    }

    public final void M(long j, boolean z) {
        if (this.F0 == j && !z) {
            L();
            return;
        }
        this.g1 = true;
        this.U0.clear();
        this.V0.clear();
        this.W0.clear();
        this.X0.clear();
        this.Y0.clear();
        this.Z0.clear();
        this.b1.clear();
        this.c1.clear();
        this.E0.g();
        x(0, false);
        this.p1 = 0;
        this.L0 = null;
        this.Q0 = null;
        this.F0 = j;
        of7 U0 = fg7.s1(this.M0).U0(j);
        this.T0 = U0;
        U0.h.getMessagesStorage().a.c(new mf7(U0, (byte) 0));
    }

    public final void N(int i, int i2) {
        this.n1 = i;
        this.o1 = i2;
        vx8 vx8Var = this.E0;
        if (vx8Var != null) {
            ArrayList arrayList = vx8Var.c;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (((tx8) arrayList.get(i3)).c != null) {
                    rx8 rx8Var = ((tx8) arrayList.get(i3)).c;
                    int i4 = this.n1;
                    int i5 = this.o1;
                    rx8Var.t(i4, i4, i5, i5);
                }
            }
        }
    }

    public final void O(jq5 jq5Var, float f) {
        if (jq5Var != null) {
            int i = 0;
            while (true) {
                ArrayList arrayList = this.Y0;
                if (i >= arrayList.size()) {
                    break;
                } else if (arrayList.get(i) == jq5Var) {
                    this.c1.set(i, Float.valueOf(f));
                    SparseArray sparseArray = this.e1;
                    if (sparseArray.get(i) != null) {
                        ((RadialProgress2) sparseArray.get(i)).o(true, f);
                    }
                } else {
                    i++;
                }
            }
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                getChildAt(i2).invalidate();
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        of7 of7Var;
        int i3;
        TLRPC.User user;
        ArrayList arrayList;
        jq5 jq5Var;
        int i4;
        boolean z;
        boolean z2;
        int i5;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        jq5 jq5Var2;
        Integer num;
        ArrayList<TLRPC.PhotoSize> arrayList4;
        TLRPC.PhotoSize photoSize;
        boolean z3;
        boolean z4;
        TLRPC.User user2;
        boolean z5;
        boolean z6;
        int i7;
        boolean z7;
        TLRPC.Photo photo;
        Integer num2 = -1;
        int i8 = nr7.f3;
        ArrayList arrayList5 = this.V0;
        ArrayList arrayList6 = this.U0;
        if (i == i8) {
            of7 of7Var2 = (of7) objArr[0];
            if (this.T0 == of7Var2) {
                ArrayList arrayList7 = new ArrayList(of7Var2.b);
                if (!arrayList7.isEmpty() || !of7Var2.c) {
                    this.k1 = -1;
                    this.l1 = -1;
                    int i9 = this.M0;
                    TLRPC.User X1 = fg7.s1(i9).X1(Long.valueOf(this.F0));
                    TLRPC.UserFull Y1 = fg7.s1(i9).Y1(this.F0);
                    if (Y1 != null && (photo = Y1.personal_photo) != null) {
                        arrayList7.add(0, photo);
                        this.k1 = 0;
                    }
                    if (X1 != null && X1.self && ogc.s(Y1)) {
                        arrayList7.add(Y1.fallback_photo);
                        this.l1 = arrayList7.size() - 1;
                    }
                    arrayList5.clear();
                    arrayList6.clear();
                    ArrayList arrayList8 = this.Y0;
                    arrayList8.clear();
                    ArrayList arrayList9 = this.X0;
                    arrayList9.clear();
                    ArrayList arrayList10 = this.Z0;
                    arrayList10.clear();
                    ArrayList arrayList11 = this.a1;
                    arrayList11.clear();
                    ArrayList arrayList12 = this.W0;
                    arrayList12.clear();
                    ArrayList arrayList13 = this.b1;
                    arrayList13.clear();
                    ArrayList arrayList14 = this.c1;
                    arrayList14.clear();
                    if (bh3.y(this.F0)) {
                        TLRPC.Chat M0 = fg7.s1(i9).M0(Long.valueOf(-this.F0));
                        jq5Var = jq5.m(i9, 0, M0);
                        arrayList = arrayList8;
                        if (jq5Var != null) {
                            arrayList.add(jq5Var);
                            user = X1;
                            arrayList10.add(jq5.m(i9, 1, M0));
                            arrayList11.add(null);
                            arrayList5.add(null);
                            TLRPC.ChatFull chatFull = this.G0;
                            if (chatFull != null && vd4.W(jq5Var.f, chatFull.chat_photo)) {
                                arrayList12.add(this.G0.chat_photo);
                                if (!this.G0.chat_photo.video_sizes.isEmpty()) {
                                    TLRPC.VideoSize y = vd4.y(1000, this.G0.chat_photo.video_sizes);
                                    arrayList9.add(jq5.j(y, this.G0.chat_photo));
                                    z7 = false;
                                    arrayList6.add(vd4.s(null, y));
                                } else {
                                    z7 = false;
                                    arrayList9.add(null);
                                    arrayList6.add(null);
                                }
                            } else {
                                z7 = false;
                                arrayList12.add(null);
                                arrayList6.add(null);
                                arrayList9.add(null);
                            }
                            arrayList13.add(num2);
                            arrayList14.add(z7);
                        } else {
                            user = X1;
                        }
                    } else {
                        user = X1;
                        arrayList = arrayList8;
                        jq5Var = null;
                    }
                    int i10 = 0;
                    while (true) {
                        int size = arrayList7.size();
                        i4 = i9;
                        z = this.K0;
                        if (i10 >= size) {
                            break;
                        }
                        TLRPC.Photo photo2 = (TLRPC.Photo) arrayList7.get(i10);
                        if (photo2 != null && !(photo2 instanceof TLRPC.TL_photoEmpty) && (arrayList4 = photo2.sizes) != null) {
                            i6 = i10;
                            arrayList2 = arrayList7;
                            ArrayList arrayList15 = arrayList14;
                            TLRPC.PhotoSize x = vd4.x(arrayList4, 50, false, null, false);
                            int size2 = photo2.sizes.size();
                            int i11 = 0;
                            while (true) {
                                if (i11 >= size2) {
                                    break;
                                }
                                TLRPC.PhotoSize photoSize2 = photo2.sizes.get(i11);
                                TLRPC.PhotoSize photoSize3 = x;
                                if (photoSize2 instanceof TLRPC.TL_photoStrippedSize) {
                                    x = photoSize2;
                                    break;
                                } else {
                                    i11++;
                                    x = photoSize3;
                                }
                            }
                            if (jq5Var != null) {
                                int size3 = photo2.sizes.size();
                                int i12 = 0;
                                while (i12 < size3) {
                                    TLRPC.FileLocation fileLocation = photo2.sizes.get(i12).location;
                                    int i13 = size3;
                                    if (fileLocation != null) {
                                        int i14 = fileLocation.local_id;
                                        i7 = i12;
                                        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = jq5Var.f;
                                        jq5Var2 = jq5Var;
                                        if (i14 == tL_fileLocationToBeDeprecated.local_id) {
                                            num = num2;
                                            if (fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                                                arrayList12.set(0, photo2);
                                                if (!photo2.video_sizes.isEmpty()) {
                                                    arrayList9.set(0, jq5.j(vd4.y(1000, photo2.video_sizes), photo2));
                                                }
                                                arrayList3 = arrayList15;
                                            } else {
                                                i12 = i7 + 1;
                                                num2 = num;
                                                size3 = i13;
                                                jq5Var = jq5Var2;
                                            }
                                        }
                                    } else {
                                        i7 = i12;
                                        jq5Var2 = jq5Var;
                                    }
                                    num = num2;
                                    i12 = i7 + 1;
                                    num2 = num;
                                    size3 = i13;
                                    jq5Var = jq5Var2;
                                }
                            }
                            jq5Var2 = jq5Var;
                            num = num2;
                            TLRPC.PhotoSize x2 = vd4.x(photo2.sizes, 640, false, null, false);
                            if (x2 != null) {
                                int i15 = photo2.dc_id;
                                if (i15 != 0) {
                                    TLRPC.FileLocation fileLocation2 = x2.location;
                                    fileLocation2.dc_id = i15;
                                    fileLocation2.file_reference = photo2.file_reference;
                                }
                                jq5 i16 = jq5.i(x2, photo2);
                                if (i16 != null) {
                                    jq5 jq5Var3 = this.Q0;
                                    if (jq5Var3 != null && jq5Var3.s == i16.s && !z && this.F0 != bgc.h(i4).e()) {
                                        arrayList5.add(null);
                                        arrayList.add(this.Q0);
                                        jq5 jq5Var4 = this.R0;
                                        if (jq5Var4 == null) {
                                            jq5Var4 = jq5.i(x, photo2);
                                        }
                                        arrayList10.add(jq5Var4);
                                        if (!photo2.video_sizes.isEmpty()) {
                                            TLRPC.VideoSize y2 = vd4.y(1000, photo2.video_sizes);
                                            TLRPC.VideoSize T = vd4.T(photo2);
                                            if (T != null) {
                                                user2 = user;
                                                if (user != null && user2.premium) {
                                                    z6 = true;
                                                } else {
                                                    z6 = false;
                                                }
                                                arrayList11.add(new mic(T, z6, 2));
                                                z5 = false;
                                                arrayList9.add(null);
                                                arrayList6.add(null);
                                            } else {
                                                user2 = user;
                                                z5 = false;
                                                arrayList11.add(null);
                                                arrayList9.add(jq5.j(y2, photo2));
                                                arrayList6.add(vd4.s(null, y2));
                                            }
                                        } else {
                                            user2 = user;
                                            z5 = false;
                                            arrayList11.add(this.S0);
                                            arrayList9.add(null);
                                            arrayList6.add(null);
                                        }
                                        arrayList12.add(z5);
                                        arrayList13.add(num);
                                        arrayList3 = arrayList15;
                                        arrayList3.add(z5);
                                        user = user2;
                                    } else {
                                        TLRPC.User user3 = user;
                                        arrayList.add(i16);
                                        if (x instanceof TLRPC.TL_photoStrippedSize) {
                                            photoSize = x2;
                                        } else {
                                            photoSize = x;
                                        }
                                        arrayList5.add(vd4.s(null, photoSize));
                                        arrayList10.add(jq5.i(x, photo2));
                                        if (!photo2.video_sizes.isEmpty()) {
                                            TLRPC.VideoSize y3 = vd4.y(1000, photo2.video_sizes);
                                            TLRPC.VideoSize T2 = vd4.T(photo2);
                                            if (T2 != null) {
                                                if (user3 != null && user3.premium) {
                                                    z4 = true;
                                                } else {
                                                    z4 = false;
                                                }
                                                user = user3;
                                                arrayList11.add(new mic(T2, z4, 2));
                                                z3 = false;
                                                arrayList9.add(null);
                                                arrayList6.add(null);
                                            } else {
                                                user = user3;
                                                z3 = false;
                                                arrayList11.add(null);
                                                arrayList9.add(jq5.j(y3, photo2));
                                                arrayList6.add(vd4.s(null, y3));
                                            }
                                        } else {
                                            user = user3;
                                            z3 = false;
                                            arrayList9.add(null);
                                            arrayList6.add(null);
                                            arrayList11.add(null);
                                        }
                                        arrayList12.add(photo2);
                                        arrayList13.add(Integer.valueOf(x2.size));
                                        arrayList3 = arrayList15;
                                        arrayList3.add(z3);
                                    }
                                }
                            }
                            arrayList3 = arrayList15;
                        } else {
                            i6 = i10;
                            arrayList2 = arrayList7;
                            arrayList3 = arrayList14;
                            jq5Var2 = jq5Var;
                            num = num2;
                            arrayList12.add(null);
                            arrayList.add(null);
                            arrayList10.add(null);
                            arrayList11.add(null);
                            arrayList5.add(null);
                            arrayList9.add(null);
                            arrayList6.add(null);
                            arrayList13.add(num);
                            arrayList3.add(null);
                        }
                        i10 = i6 + 1;
                        arrayList14 = arrayList3;
                        num2 = num;
                        i9 = i4;
                        arrayList7 = arrayList2;
                        jq5Var = jq5Var2;
                    }
                    int size4 = arrayList10.size();
                    if (size4 > 1) {
                        int i17 = 0;
                        while (true) {
                            if (size4 > 2) {
                                i5 = 2;
                            } else {
                                i5 = 1;
                            }
                            if (i17 >= i5) {
                                break;
                            }
                            vd4.H(i4).X((jq5) arrayList10.get(i17 == 0 ? 1 : size4 - 1), null, null, 0, 1);
                            i17++;
                        }
                    }
                    getAdapter().g();
                    boolean z8 = this.I0;
                    if (z) {
                        if (!z8 || this.g1) {
                            L();
                        }
                    } else if (!z8 || this.g1) {
                        L();
                        getAdapter().g();
                        B(0.0f, getRealPosition());
                    }
                    if (this.l1 < 0 && this.k1 < 0) {
                        z2 = false;
                        B(0.0f, 0);
                    } else {
                        z2 = false;
                    }
                    this.g1 = z2;
                    sx8 sx8Var = this.H0;
                    if (sx8Var != null) {
                        sx8Var.c();
                    }
                    jq5 jq5Var5 = this.r1;
                    if (jq5Var5 != null) {
                        A(jq5Var5, this.s1);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int i18 = nr7.Y1;
        SparseArray sparseArray = this.e1;
        if (i == i18) {
            String str = (String) objArr[0];
            for (int i19 = 0; i19 < arrayList5.size(); i19++) {
                String str2 = (String) arrayList6.get(i19);
                if (str2 == null) {
                    str2 = (String) arrayList5.get(i19);
                }
                if (str2 != null && TextUtils.equals(str, str2)) {
                    RadialProgress2 radialProgress2 = (RadialProgress2) sparseArray.get(i19);
                    if (radialProgress2 != null) {
                        radialProgress2.o(true, 1.0f);
                    }
                    invalidate();
                }
            }
        } else if (i == nr7.X1) {
            String str3 = (String) objArr[0];
            for (int i20 = 0; i20 < arrayList5.size(); i20++) {
                String str4 = (String) arrayList6.get(i20);
                if (str4 == null) {
                    str4 = (String) arrayList5.get(i20);
                }
                if (str4 != null && TextUtils.equals(str3, str4)) {
                    RadialProgress2 radialProgress22 = (RadialProgress2) sparseArray.get(i20);
                    if (radialProgress22 != null) {
                        radialProgress22.o(true, Math.min(1.0f, ((float) ((Long) objArr[1]).longValue()) / ((float) ((Long) objArr[2]).longValue())));
                    }
                    invalidate();
                }
            }
        } else if (i == nr7.c0 && this.d1 == 0 && (of7Var = this.T0) != null) {
            of7Var.f();
            of7 of7Var3 = this.T0;
            int currentItem = getCurrentItem();
            vx8 vx8Var = this.E0;
            if (vx8Var != null) {
                i3 = vx8Var.j();
            } else {
                i3 = 0;
            }
            of7Var3.b(currentItem - i3, true);
        }
    }

    public ox8 getBlurDrawer() {
        return this.q1;
    }

    public float getCurrentItemProgress() {
        km m;
        ne0 currentItemView = getCurrentItemView();
        if (currentItemView == null || (m = currentItemView.getImageReceiver().m()) == null) {
            return 0.0f;
        }
        return m.n();
    }

    public ne0 getCurrentItemView() {
        vx8 vx8Var = this.E0;
        if (vx8Var != null) {
            ArrayList arrayList = vx8Var.c;
            if (!arrayList.isEmpty()) {
                return ((tx8) arrayList.get(getCurrentItem())).c;
            }
            return null;
        }
        return null;
    }

    public long getDialogId() {
        return this.F0;
    }

    public int getRealCount() {
        int size = this.W0.size();
        if (this.j1) {
            return size + 1;
        }
        return size;
    }

    public int getRealPosition() {
        return this.E0.k(getCurrentItem());
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.D0.getScrollState() != 0) {
            return false;
        }
        if (getParent() != null && getParent().getParent() != null) {
            getParent().getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ox8 ox8Var = this.q1;
        if (ox8Var != null) {
            ox8Var.setTranslationY(getHeight() - this.q1.getMeasuredHeight());
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        ox8 ox8Var = this.q1;
        if (ox8Var != null) {
            ox8Var.H = true;
            ox8Var.postInvalidateOnAnimation();
        }
    }

    @Override
    public final boolean onTouchEvent(android.view.MotionEvent r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wx8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override
    public void setAlpha(float f) {
        super.setAlpha(f);
        ox8 ox8Var = this.q1;
        if (ox8Var != null) {
            ox8Var.setAlpha(f);
        }
    }

    public void setAnimatedFileMaybe(km kmVar) {
        vx8 vx8Var;
        if (kmVar != null && (vx8Var = this.E0) != null) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = getChildAt(i);
                if ((childAt instanceof ne0) && vx8Var.k(vx8Var.d.indexOf(childAt)) == 0) {
                    ne0 ne0Var = (ne0) childAt;
                    km m = ne0Var.getImageReceiver().m();
                    if (m != kmVar) {
                        if (m != null) {
                            m.w(ne0Var);
                        }
                        ne0Var.setImageDrawable(kmVar);
                        kmVar.f(this);
                        kmVar.S = true;
                    }
                }
            }
        }
    }

    public void setChatInfo(TLRPC.ChatFull chatFull) {
        this.G0 = chatFull;
        ArrayList arrayList = this.W0;
        if (!arrayList.isEmpty() && arrayList.get(0) == null && this.G0 != null) {
            ArrayList arrayList2 = this.Y0;
            if (arrayList2.get(0) != null && vd4.W(((jq5) arrayList2.get(0)).f, this.G0.chat_photo)) {
                arrayList.set(0, this.G0.chat_photo);
                boolean isEmpty = this.G0.chat_photo.video_sizes.isEmpty();
                ArrayList arrayList3 = this.U0;
                ArrayList arrayList4 = this.X0;
                if (!isEmpty) {
                    TLRPC.VideoSize y = vd4.y(1000, this.G0.chat_photo.video_sizes);
                    arrayList4.set(0, jq5.j(y, this.G0.chat_photo));
                    arrayList3.set(0, vd4.s(null, y));
                    sx8 sx8Var = this.H0;
                    if (sx8Var != null) {
                        sx8Var.c();
                    }
                } else {
                    arrayList4.set(0, null);
                    arrayList3.add(0, null);
                }
                this.c1.set(0, null);
                this.E0.g();
            }
        }
    }

    public void setCreateThumbFromParent(boolean z) {
        this.f1 = z;
    }

    public void setData(long j) {
        M(j, false);
    }

    public void setHasActiveVideo(boolean z) {
        this.j1 = z;
    }

    public void setImagesLayerNum(int i) {
        this.m1 = i;
    }

    public void setInvalidateWithParent(boolean z) {
        this.h1 = z;
    }

    public void setParentAvatarImage(ne0 ne0Var) {
        vx8 vx8Var = this.E0;
        if (vx8Var != null) {
            vx8Var.g = ne0Var;
        }
    }

    public void setPinchToZoomHelper(ri8 ri8Var) {
        this.i1 = ri8Var;
    }

    @Override
    public void setVisibility(int i) {
        super.setVisibility(i);
        ox8 ox8Var = this.q1;
        if (ox8Var != null) {
            ox8Var.setVisibility(i);
        }
    }

    public void setCustomAvatarProgress(float f) {
    }

    public wx8(Activity activity, a aVar, tb9 tb9Var, cc0 cc0Var) {
        super(activity);
        this.y0 = new PointF();
        this.B0 = true;
        this.C0 = true;
        int i = bgc.t0;
        this.M0 = i;
        this.N0 = new Path();
        this.O0 = new RectF();
        this.P0 = new float[8];
        this.U0 = new ArrayList();
        this.V0 = new ArrayList();
        this.W0 = new ArrayList();
        this.X0 = new ArrayList();
        this.Y0 = new ArrayList();
        this.Z0 = new ArrayList();
        this.a1 = new ArrayList();
        this.b1 = new ArrayList();
        this.c1 = new ArrayList();
        this.e1 = new SparseArray();
        this.f1 = true;
        this.k1 = -1;
        this.l1 = -1;
        setOffscreenPageLimit(2);
        this.q1 = null;
        this.K0 = false;
        this.D0 = tb9Var;
        ConnectionsManager.generateClassGuid();
        this.A0 = aVar;
        this.z0 = ViewConfiguration.get(activity).getScaledTouchSlop();
        this.H0 = cc0Var;
        b(new px8(this));
        vx8 vx8Var = new vx8(this, getContext(), null);
        this.E0 = vx8Var;
        setAdapter((ij2) vx8Var);
        nr7.f(i).b(this, nr7.b0);
        nr7.f(i).b(this, nr7.Y1);
        nr7.f(i).b(this, nr7.X1);
        nr7.f(i).b(this, nr7.c0);
        nr7.f(i).b(this, nr7.f3);
        this.T0 = null;
    }
}
