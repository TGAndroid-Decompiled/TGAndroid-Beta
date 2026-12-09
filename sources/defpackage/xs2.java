package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Log;
import android.util.SparseArray;
import com.google.firebase.components.ComponentRegistrar;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;
public final class xs2 implements qs2, fnb {
    public static final vs2 n = new vs2((byte) 0);
    public static final byte[] r = {0, 7, 8, 15};
    public static final byte[] s = {0, 119, -120, -1};
    public static final byte[] w = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    public xs2(Executor executor, ArrayList arrayList, ArrayList arrayList2, us2 us2Var) {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.f = new AtomicReference();
        g74 g74Var = new g74(executor);
        this.e = g74Var;
        this.h = us2Var;
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        arrayList3.add(fs2.c(g74Var, g74.class, tmb.class, n69.class));
        arrayList3.add(fs2.c(this, xs2.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            fs2 fs2Var = (fs2) obj;
            if (fs2Var != null) {
                arrayList3.add(fs2Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((g59) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(((us2) this.h).e(componentRegistrar));
                        it.remove();
                    }
                } catch (qx5 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((fs2) it2.next()).b.toArray();
                int length = array.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        Object obj3 = array[i4];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (((HashSet) this.d).contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            ((HashSet) this.d).add(obj3.toString());
                        }
                        i4++;
                    }
                }
            }
            if (((HashMap) this.a).isEmpty()) {
                rpe.a(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(((HashMap) this.a).keySet());
                arrayList6.addAll(arrayList3);
                rpe.a(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                fs2 fs2Var2 = (fs2) obj4;
                ((HashMap) this.a).put(fs2Var2, new b86(new ws2(this, fs2Var2, (byte) 0)));
            }
            arrayList5.addAll(t(arrayList3));
            arrayList5.addAll(u());
            s();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) this.f).get();
        if (bool != null) {
            i((HashMap) this.a, bool.booleanValue());
        }
    }

    public static byte[] g(int i, int i2, kf1 kf1Var) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) kf1Var.f(i2);
        }
        return bArr;
    }

    public static int[] j() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i6 = 1; i6 < 16; i6++) {
            if (i6 < 8) {
                if ((i6 & 1) != 0) {
                    i3 = 255;
                } else {
                    i3 = 0;
                }
                if ((i6 & 2) != 0) {
                    i4 = 255;
                } else {
                    i4 = 0;
                }
                if ((i6 & 4) != 0) {
                    i5 = 255;
                } else {
                    i5 = 0;
                }
                iArr[i6] = l(255, i3, i4, i5);
            } else {
                int i7 = 127;
                if ((i6 & 1) != 0) {
                    i = 127;
                } else {
                    i = 0;
                }
                if ((i6 & 2) != 0) {
                    i2 = 127;
                } else {
                    i2 = 0;
                }
                if ((i6 & 4) == 0) {
                    i7 = 0;
                }
                iArr[i6] = l(255, i, i2, i7);
            }
        }
        return iArr;
    }

    public static int[] k() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i19 = 0; i19 < 256; i19++) {
            int i20 = 255;
            if (i19 < 8) {
                if ((i19 & 1) != 0) {
                    i17 = 255;
                } else {
                    i17 = 0;
                }
                if ((i19 & 2) != 0) {
                    i18 = 255;
                } else {
                    i18 = 0;
                }
                if ((i19 & 4) == 0) {
                    i20 = 0;
                }
                iArr[i19] = l(63, i17, i18, i20);
            } else {
                int i21 = i19 & 136;
                int i22 = 170;
                int i23 = 85;
                if (i21 != 0) {
                    if (i21 != 8) {
                        int i24 = 43;
                        if (i21 != 128) {
                            if (i21 == 136) {
                                if ((i19 & 1) != 0) {
                                    i13 = 43;
                                } else {
                                    i13 = 0;
                                }
                                if ((i19 & 16) != 0) {
                                    i14 = 85;
                                } else {
                                    i14 = 0;
                                }
                                int i25 = i13 + i14;
                                if ((i19 & 2) != 0) {
                                    i15 = 43;
                                } else {
                                    i15 = 0;
                                }
                                if ((i19 & 32) != 0) {
                                    i16 = 85;
                                } else {
                                    i16 = 0;
                                }
                                int i26 = i15 + i16;
                                if ((i19 & 4) == 0) {
                                    i24 = 0;
                                }
                                if ((i19 & 64) == 0) {
                                    i23 = 0;
                                }
                                iArr[i19] = l(255, i25, i26, i24 + i23);
                            }
                        } else {
                            if ((i19 & 1) != 0) {
                                i9 = 43;
                            } else {
                                i9 = 0;
                            }
                            int i27 = i9 + 127;
                            if ((i19 & 16) != 0) {
                                i10 = 85;
                            } else {
                                i10 = 0;
                            }
                            int i28 = i27 + i10;
                            if ((i19 & 2) != 0) {
                                i11 = 43;
                            } else {
                                i11 = 0;
                            }
                            int i29 = i11 + 127;
                            if ((i19 & 32) != 0) {
                                i12 = 85;
                            } else {
                                i12 = 0;
                            }
                            int i30 = i29 + i12;
                            if ((i19 & 4) == 0) {
                                i24 = 0;
                            }
                            int i31 = i24 + 127;
                            if ((i19 & 64) == 0) {
                                i23 = 0;
                            }
                            iArr[i19] = l(255, i28, i30, i31 + i23);
                        }
                    } else {
                        if ((i19 & 1) != 0) {
                            i5 = 85;
                        } else {
                            i5 = 0;
                        }
                        if ((i19 & 16) != 0) {
                            i6 = 170;
                        } else {
                            i6 = 0;
                        }
                        int i32 = i5 + i6;
                        if ((i19 & 2) != 0) {
                            i7 = 85;
                        } else {
                            i7 = 0;
                        }
                        if ((i19 & 32) != 0) {
                            i8 = 170;
                        } else {
                            i8 = 0;
                        }
                        int i33 = i7 + i8;
                        if ((i19 & 4) == 0) {
                            i23 = 0;
                        }
                        if ((i19 & 64) == 0) {
                            i22 = 0;
                        }
                        iArr[i19] = l(127, i32, i33, i23 + i22);
                    }
                } else {
                    if ((i19 & 1) != 0) {
                        i = 85;
                    } else {
                        i = 0;
                    }
                    if ((i19 & 16) != 0) {
                        i2 = 170;
                    } else {
                        i2 = 0;
                    }
                    int i34 = i + i2;
                    if ((i19 & 2) != 0) {
                        i3 = 85;
                    } else {
                        i3 = 0;
                    }
                    if ((i19 & 32) != 0) {
                        i4 = 170;
                    } else {
                        i4 = 0;
                    }
                    int i35 = i3 + i4;
                    if ((i19 & 4) == 0) {
                        i23 = 0;
                    }
                    if ((i19 & 64) == 0) {
                        i22 = 0;
                    }
                    iArr[i19] = l(255, i34, i35, i23 + i22);
                }
            }
        }
        return iArr;
    }

    public static int l(int i, int i2, int i3, int i4) {
        return (i << 24) | (i2 << 16) | (i3 << 8) | i4;
    }

    public static void o(byte[] bArr, int[] iArr, int i, int i2, int i3, Paint paint, Canvas canvas) {
        byte[] bArr2;
        boolean z;
        byte b;
        int i4;
        int f;
        int f2;
        int i5;
        byte[] bArr3;
        boolean z2;
        int i6;
        int f3;
        int i7;
        int i8;
        int i9;
        int i10;
        byte[] bArr4;
        boolean z3;
        int f4;
        int i11;
        Paint paint2 = paint;
        kf1 kf1Var = new kf1(bArr.length, bArr);
        int i12 = i2;
        int i13 = i3;
        byte[] bArr5 = null;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        while (kf1Var.b() != 0) {
            int i14 = 8;
            int f5 = kf1Var.f(8);
            if (f5 != 240) {
                int i15 = 3;
                int i16 = 2;
                int i17 = 4;
                switch (f5) {
                    case 16:
                        if (i == 3) {
                            if (bArr5 == null) {
                                bArr2 = s;
                            } else {
                                bArr2 = bArr5;
                            }
                        } else if (i == 2) {
                            if (bArr7 == null) {
                                bArr2 = r;
                            } else {
                                bArr2 = bArr7;
                            }
                        } else {
                            bArr2 = null;
                        }
                        boolean z4 = false;
                        while (true) {
                            int f6 = kf1Var.f(2);
                            if (f6 != 0) {
                                z = z4;
                                b = f6;
                                i4 = 1;
                            } else {
                                if (kf1Var.e()) {
                                    f = kf1Var.f(3) + 3;
                                    z = z4;
                                    f2 = kf1Var.f(2);
                                } else {
                                    if (kf1Var.e()) {
                                        z = z4;
                                        i4 = 1;
                                    } else {
                                        int f7 = kf1Var.f(2);
                                        if (f7 != 0) {
                                            if (f7 != 1) {
                                                if (f7 != 2) {
                                                    if (f7 != 3) {
                                                        z = z4;
                                                    } else {
                                                        f = kf1Var.f(8) + 29;
                                                        f2 = kf1Var.f(2);
                                                        z = z4;
                                                    }
                                                } else {
                                                    i4 = kf1Var.f(4) + 12;
                                                    b = kf1Var.f(2);
                                                    z = z4;
                                                }
                                            } else {
                                                z = z4;
                                                i4 = 2;
                                            }
                                        } else {
                                            z = true;
                                        }
                                        b = 0;
                                        i4 = 0;
                                    }
                                    b = 0;
                                }
                                i4 = f;
                                b = f2;
                            }
                            if (i4 != 0 && paint2 != null) {
                                if (bArr2 != null) {
                                    b = bArr2[b];
                                }
                                paint2.setColor(iArr[b]);
                                i5 = i12;
                                canvas.drawRect(i12, i13, i12 + i4, i13 + 1, paint2);
                            } else {
                                i5 = i12;
                            }
                            i12 = i5 + i4;
                            if (z) {
                                kf1Var.c();
                                continue;
                            } else {
                                paint2 = paint;
                                z4 = z;
                            }
                        }
                    case 17:
                        if (i == 3) {
                            if (bArr6 == null) {
                                bArr4 = w;
                            } else {
                                bArr4 = bArr6;
                            }
                            bArr3 = bArr4;
                        } else {
                            bArr3 = null;
                        }
                        boolean z5 = false;
                        while (true) {
                            int f8 = kf1Var.f(i17);
                            if (f8 != 0) {
                                z2 = z5;
                                i7 = f8;
                                i6 = 1;
                            } else if (!kf1Var.e()) {
                                int f9 = kf1Var.f(i15);
                                if (f9 != 0) {
                                    i6 = f9 + 2;
                                    z2 = z5;
                                    i7 = 0;
                                } else {
                                    z2 = true;
                                    i6 = 0;
                                    i7 = 0;
                                }
                            } else {
                                if (!kf1Var.e()) {
                                    i6 = kf1Var.f(i16) + 4;
                                    i7 = kf1Var.f(i17);
                                } else {
                                    int f10 = kf1Var.f(i16);
                                    if (f10 != 0) {
                                        if (f10 != 1) {
                                            if (f10 != i16) {
                                                if (f10 != i15) {
                                                    z2 = z5;
                                                    i6 = 0;
                                                } else {
                                                    i6 = kf1Var.f(i14) + 25;
                                                    f3 = kf1Var.f(i17);
                                                }
                                            } else {
                                                i6 = kf1Var.f(i17) + 9;
                                                f3 = kf1Var.f(i17);
                                            }
                                            i7 = f3;
                                        } else {
                                            z2 = z5;
                                            i6 = i16;
                                        }
                                    } else {
                                        z2 = z5;
                                        i6 = 1;
                                    }
                                    i7 = 0;
                                }
                                z2 = z5;
                            }
                            if (i6 != 0 && paint2 != null) {
                                if (bArr3 != null) {
                                    i7 = bArr3[i7];
                                }
                                paint2.setColor(iArr[i7]);
                                i9 = i15;
                                i10 = 2;
                                i8 = i12;
                                canvas.drawRect(i12, i13, i12 + i6, i13 + 1, paint2);
                            } else {
                                i8 = i12;
                                i9 = i15;
                                i10 = i16;
                            }
                            i12 = i8 + i6;
                            if (z2) {
                                kf1Var.c();
                                continue;
                            } else {
                                z5 = z2;
                                i15 = i9;
                                i16 = i10;
                                i17 = 4;
                                i14 = 8;
                            }
                        }
                    case 18:
                        boolean z6 = false;
                        while (true) {
                            int f11 = kf1Var.f(8);
                            if (f11 != 0) {
                                z3 = z6;
                                f4 = 1;
                            } else if (!kf1Var.e()) {
                                int f12 = kf1Var.f(7);
                                if (f12 != 0) {
                                    z3 = z6;
                                    f4 = f12;
                                    f11 = 0;
                                } else {
                                    z3 = true;
                                    f11 = 0;
                                    f4 = 0;
                                }
                            } else {
                                z3 = z6;
                                f4 = kf1Var.f(7);
                                f11 = kf1Var.f(8);
                            }
                            if (f4 != 0 && paint2 != null) {
                                paint2.setColor(iArr[f11]);
                                i11 = i12;
                                canvas.drawRect(i12, i13, i12 + f4, i13 + 1, paint2);
                            } else {
                                i11 = i12;
                            }
                            i12 = i11 + f4;
                            if (z3) {
                                continue;
                            } else {
                                z6 = z3;
                            }
                        }
                    default:
                        switch (f5) {
                            case 32:
                                bArr7 = g(4, 4, kf1Var);
                                continue;
                            case 33:
                                bArr5 = g(4, 8, kf1Var);
                                continue;
                            case 34:
                                bArr6 = g(16, 8, kf1Var);
                                continue;
                                continue;
                        }
                }
            } else {
                i13 += 2;
                i12 = i2;
            }
            paint2 = paint;
        }
    }

    public static su3 p(kf1 kf1Var, int i) {
        int[] iArr;
        int f;
        int i2;
        int f2;
        int f3;
        int i3;
        int i4 = 8;
        int f4 = kf1Var.f(8);
        kf1Var.n(8);
        int i5 = 2;
        int i6 = i - 2;
        int i7 = 0;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] j = j();
        int[] k = k();
        while (i6 > 0) {
            int f5 = kf1Var.f(i4);
            int f6 = kf1Var.f(i4);
            if ((f6 & 128) != 0) {
                iArr = iArr2;
            } else if ((f6 & 64) != 0) {
                iArr = j;
            } else {
                iArr = k;
            }
            if ((f6 & 1) != 0) {
                f3 = kf1Var.f(i4);
                i3 = kf1Var.f(i4);
                f = kf1Var.f(i4);
                f2 = kf1Var.f(i4);
                i2 = i6 - 6;
            } else {
                int f7 = kf1Var.f(4) << 4;
                f = kf1Var.f(4) << 4;
                i2 = i6 - 4;
                f2 = kf1Var.f(i5) << 6;
                f3 = kf1Var.f(6) << i5;
                i3 = f7;
            }
            if (f3 == 0) {
                i3 = i7;
                f = i3;
                f2 = 255;
            }
            double d = f3;
            double d2 = i3 - 128;
            double d3 = f - 128;
            iArr[f5] = l((byte) (255 - (f2 & 255)), wkc.i((int) ((1.402d * d2) + d), 0, 255), wkc.i((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, 255), wkc.i((int) ((d3 * 1.772d) + d), 0, 255));
            i6 = i2;
            i7 = 0;
            f4 = f4;
            k = k;
            i4 = 8;
            i5 = 2;
        }
        return new su3(f4, iArr2, j, k);
    }

    public static uu3 q(kf1 kf1Var) {
        byte[] bArr;
        int f = kf1Var.f(16);
        kf1Var.n(4);
        int f2 = kf1Var.f(2);
        boolean e = kf1Var.e();
        kf1Var.n(1);
        byte[] bArr2 = wkc.b;
        if (f2 == 1) {
            kf1Var.n(kf1Var.f(8) << 4);
        } else if (f2 == 0) {
            int f3 = kf1Var.f(16);
            int f4 = kf1Var.f(16);
            if (f3 > 0) {
                bArr2 = new byte[f3];
                kf1Var.i(f3, bArr2);
            }
            if (f4 > 0) {
                bArr = new byte[f4];
                kf1Var.i(f4, bArr);
                return new uu3(f, e, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new uu3(f, e, bArr2, bArr);
    }

    @Override
    public final Object a(Class cls) {
        return f(r89.a(cls));
    }

    @Override
    public final Set b(r89 r89Var) {
        g59 g59Var;
        synchronized (this) {
            g59Var = (d86) ((HashMap) this.c).get(r89Var);
            if (g59Var == null) {
                g59Var = n;
            }
        }
        return (Set) g59Var.get();
    }

    @Override
    public final g59 c(Class cls) {
        return e(r89.a(cls));
    }

    @Override
    public final s18 d(r89 r89Var) {
        g59 e = e(r89Var);
        if (e == null) {
            return new s18(s18.c, s18.d);
        }
        if (e instanceof s18) {
            return (s18) e;
        }
        return new s18(null, e);
    }

    @Override
    public final synchronized g59 e(r89 r89Var) {
        q5f.a(r89Var, "Null interface requested.");
        return (g59) ((HashMap) this.b).get(r89Var);
    }

    @Override
    public final Object f(r89 r89Var) {
        g59 e = e(r89Var);
        if (e == null) {
            return null;
        }
        return e.get();
    }

    @Override
    public final vmb h(int i, int i2, byte[] bArr) {
        return op9.c(this, bArr, i2);
    }

    public final void i(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            g59 g59Var = (g59) entry.getValue();
            byte b = ((fs2) entry.getKey()).d;
            if (b == 1 || (b == 2 && z)) {
                g59Var.get();
            }
        }
        g74 g74Var = (g74) this.e;
        synchronized (g74Var) {
            arrayDeque = g74Var.b;
            if (arrayDeque != null) {
                g74Var.b = null;
            } else {
                arrayDeque = null;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                throw j07.l(it);
            }
        }
    }

    @Override
    public final void m(byte[] bArr, int i, int i2, enb enbVar, uv2 uv2Var) {
        y63 y63Var;
        SparseArray sparseArray;
        int i3;
        int i4;
        ArrayList arrayList;
        Paint paint;
        int i5;
        int i6;
        SparseArray sparseArray2;
        int i7;
        wu3 wu3Var;
        int i8;
        int i9;
        int[] iArr;
        Paint paint2;
        int i10;
        int[] iArr2;
        SparseArray sparseArray3;
        int i11;
        Paint paint3;
        int i12;
        wu3 wu3Var2;
        int i13;
        int i14;
        int i15;
        int i16;
        xs2 xs2Var = this;
        kf1 kf1Var = new kf1(i + i2, bArr);
        kf1Var.l(i);
        Paint paint4 = (Paint) xs2Var.b;
        Canvas canvas = (Canvas) xs2Var.c;
        yu3 yu3Var = (yu3) xs2Var.f;
        SparseArray sparseArray4 = yu3Var.f;
        SparseArray sparseArray5 = yu3Var.g;
        int i17 = yu3Var.b;
        SparseArray sparseArray6 = yu3Var.c;
        SparseArray sparseArray7 = yu3Var.d;
        SparseArray sparseArray8 = yu3Var.e;
        int i18 = yu3Var.a;
        while (kf1Var.b() >= 48 && kf1Var.f(8) == 15) {
            int f = kf1Var.f(8);
            int f2 = kf1Var.f(16);
            int f3 = kf1Var.f(16);
            int d = kf1Var.d() + f3;
            if ((f3 << 3) > kf1Var.b()) {
                ood.f("DvbParser", "Data field length exceeds limit");
                kf1Var.n(kf1Var.b());
                sparseArray3 = sparseArray5;
                i11 = i17;
                paint3 = paint4;
                i12 = i18;
            } else {
                switch (f) {
                    case 16:
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        if (f2 == i18) {
                            bl0 bl0Var = yu3Var.i;
                            int i19 = 8;
                            kf1Var.f(8);
                            int f4 = kf1Var.f(4);
                            int f5 = kf1Var.f(2);
                            kf1Var.n(2);
                            int i20 = f3 - 2;
                            SparseArray sparseArray9 = new SparseArray();
                            while (i20 > 0) {
                                int f6 = kf1Var.f(i19);
                                kf1Var.n(i19);
                                sparseArray9.put(f6, new vu3(kf1Var.f(16), kf1Var.f(16)));
                                i18 = i18;
                                i20 -= 6;
                                i19 = 8;
                            }
                            i12 = i18;
                            bl0 bl0Var2 = new bl0(f4, f5, sparseArray9);
                            if (f5 != 0) {
                                yu3Var.i = bl0Var2;
                                sparseArray6.clear();
                                sparseArray7.clear();
                                sparseArray8.clear();
                                break;
                            } else if (bl0Var != null && bl0Var.b != f4) {
                                yu3Var.i = bl0Var2;
                                break;
                            }
                        }
                        i12 = i18;
                        break;
                    case 17:
                        bl0 bl0Var3 = yu3Var.i;
                        if (f2 == i18 && bl0Var3 != null) {
                            int f7 = kf1Var.f(8);
                            kf1Var.n(4);
                            boolean e = kf1Var.e();
                            kf1Var.n(3);
                            int f8 = kf1Var.f(16);
                            int f9 = kf1Var.f(16);
                            kf1Var.f(3);
                            int f10 = kf1Var.f(3);
                            int i21 = 2;
                            kf1Var.n(2);
                            int f11 = kf1Var.f(8);
                            int f12 = kf1Var.f(8);
                            int f13 = kf1Var.f(4);
                            int f14 = kf1Var.f(2);
                            kf1Var.n(2);
                            int i22 = f3 - 10;
                            SparseArray sparseArray10 = new SparseArray();
                            while (i22 > 0) {
                                int i23 = i17;
                                int i24 = i22;
                                int f15 = kf1Var.f(16);
                                int f16 = kf1Var.f(i21);
                                kf1Var.f(i21);
                                Paint paint5 = paint4;
                                int f17 = kf1Var.f(12);
                                SparseArray sparseArray11 = sparseArray5;
                                kf1Var.n(4);
                                int f18 = kf1Var.f(12);
                                int i25 = i24 - 6;
                                if (f16 == 1 || f16 == 2) {
                                    kf1Var.f(8);
                                    kf1Var.f(8);
                                    i25 = i24 - 8;
                                }
                                sparseArray10.put(f15, new xu3(f17, f18));
                                i22 = i25;
                                i17 = i23;
                                paint4 = paint5;
                                sparseArray5 = sparseArray11;
                                i21 = 2;
                            }
                            sparseArray3 = sparseArray5;
                            i11 = i17;
                            paint3 = paint4;
                            wu3 wu3Var3 = new wu3(f7, e, f8, f9, f10, f11, f12, f13, f14, sparseArray10);
                            if (bl0Var3.c == 0 && (wu3Var2 = (wu3) sparseArray6.get(f7)) != null) {
                                SparseArray sparseArray12 = wu3Var2.j;
                                for (int i26 = 0; i26 < sparseArray12.size(); i26++) {
                                    wu3Var3.j.put(sparseArray12.keyAt(i26), (xu3) sparseArray12.valueAt(i26));
                                }
                            }
                            sparseArray6.put(wu3Var3.a, wu3Var3);
                            i12 = i18;
                            break;
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 18:
                        if (f2 == i18) {
                            su3 p = p(kf1Var, f3);
                            sparseArray7.put(p.a, p);
                        } else if (f2 == i17) {
                            su3 p2 = p(kf1Var, f3);
                            sparseArray4.put(p2.a, p2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 19:
                        if (f2 == i18) {
                            uu3 q = q(kf1Var);
                            sparseArray8.put(q.a, q);
                        } else if (f2 == i17) {
                            uu3 q2 = q(kf1Var);
                            sparseArray5.put(q2.a, q2);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    case 20:
                        if (f2 == i18) {
                            kf1Var.n(4);
                            boolean e2 = kf1Var.e();
                            kf1Var.n(3);
                            int f19 = kf1Var.f(16);
                            int f20 = kf1Var.f(16);
                            if (e2) {
                                int f21 = kf1Var.f(16);
                                int f22 = kf1Var.f(16);
                                int f23 = kf1Var.f(16);
                                i13 = f22;
                                i14 = kf1Var.f(16);
                                i16 = f23;
                                i15 = f21;
                            } else {
                                i13 = f19;
                                i14 = f20;
                                i15 = 0;
                                i16 = 0;
                            }
                            yu3Var.h = new tu3(f19, f20, i15, i13, i16, i14);
                        }
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                    default:
                        sparseArray3 = sparseArray5;
                        i11 = i17;
                        paint3 = paint4;
                        i12 = i18;
                        break;
                }
                kf1Var.o(d - kf1Var.d());
            }
            i18 = i12;
            i17 = i11;
            paint4 = paint3;
            sparseArray5 = sparseArray3;
        }
        SparseArray sparseArray13 = sparseArray5;
        Paint paint6 = paint4;
        bl0 bl0Var4 = yu3Var.i;
        if (bl0Var4 == null) {
            au5 au5Var = cu5.b;
            y63Var = new y63(-9223372036854775807L, -9223372036854775807L, mh9.e);
        } else {
            tu3 tu3Var = yu3Var.h;
            if (tu3Var == null) {
                tu3Var = (tu3) xs2Var.d;
            }
            int i27 = tu3Var.b;
            int i28 = tu3Var.a;
            Bitmap bitmap = (Bitmap) xs2Var.h;
            if (bitmap == null || i28 + 1 != bitmap.getWidth() || i27 + 1 != ((Bitmap) xs2Var.h).getHeight()) {
                Bitmap createBitmap = Bitmap.createBitmap(i28 + 1, i27 + 1, Bitmap.Config.ARGB_8888);
                xs2Var.h = createBitmap;
                canvas.setBitmap(createBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray14 = (SparseArray) bl0Var4.d;
            int i29 = 0;
            while (i29 < sparseArray14.size()) {
                canvas.save();
                vu3 vu3Var = (vu3) sparseArray14.valueAt(i29);
                wu3 wu3Var4 = (wu3) sparseArray6.get(sparseArray14.keyAt(i29));
                int i30 = vu3Var.a + tu3Var.c;
                int i31 = vu3Var.b + tu3Var.e;
                int i32 = wu3Var4.c;
                int i33 = wu3Var4.f;
                SparseArray sparseArray15 = sparseArray14;
                int i34 = wu3Var4.d;
                int i35 = i27;
                int i36 = i30 + i32;
                int i37 = i28;
                SparseArray sparseArray16 = sparseArray6;
                int i38 = i31 + i34;
                int i39 = i29;
                canvas.clipRect(i30, i31, Math.min(i36, tu3Var.d), Math.min(i38, tu3Var.f));
                su3 su3Var = (su3) sparseArray7.get(i33);
                if (su3Var == null && (su3Var = (su3) sparseArray4.get(i33)) == null) {
                    su3Var = (su3) xs2Var.e;
                }
                int[] iArr3 = su3Var.b;
                int[] iArr4 = su3Var.c;
                int[] iArr5 = su3Var.d;
                tu3 tu3Var2 = tu3Var;
                SparseArray sparseArray17 = wu3Var4.j;
                SparseArray sparseArray18 = sparseArray4;
                int i40 = 0;
                while (i40 < sparseArray17.size()) {
                    int keyAt = sparseArray17.keyAt(i40);
                    SparseArray sparseArray19 = sparseArray17;
                    xu3 xu3Var = (xu3) sparseArray17.valueAt(i40);
                    uu3 uu3Var = (uu3) sparseArray8.get(keyAt);
                    int i41 = i40;
                    SparseArray sparseArray20 = sparseArray13;
                    if (uu3Var == null) {
                        uu3Var = (uu3) sparseArray20.get(keyAt);
                    }
                    uu3 uu3Var2 = uu3Var;
                    if (uu3Var2 != null) {
                        sparseArray13 = sparseArray20;
                        if (uu3Var2.b) {
                            paint2 = null;
                        } else {
                            paint2 = (Paint) xs2Var.a;
                        }
                        Paint paint7 = paint2;
                        wu3 wu3Var5 = wu3Var4;
                        int i42 = wu3Var5.e;
                        int i43 = xu3Var.a + i30;
                        int i44 = xu3Var.b + i31;
                        if (i42 == 3) {
                            sparseArray2 = sparseArray8;
                            i10 = i31;
                            iArr2 = iArr5;
                        } else {
                            sparseArray2 = sparseArray8;
                            i10 = i31;
                            if (i42 == 2) {
                                iArr2 = iArr4;
                            } else {
                                iArr2 = iArr3;
                            }
                        }
                        i8 = i30;
                        i9 = i32;
                        wu3Var = wu3Var5;
                        iArr = iArr4;
                        i6 = i34;
                        i7 = i10;
                        o(uu3Var2.c, iArr2, i42, i43, i44, paint7, canvas);
                        o(uu3Var2.d, iArr2, i42, i43, i44 + 1, paint7, canvas);
                    } else {
                        i6 = i34;
                        sparseArray13 = sparseArray20;
                        sparseArray2 = sparseArray8;
                        i7 = i31;
                        wu3Var = wu3Var4;
                        i8 = i30;
                        i9 = i32;
                        iArr = iArr4;
                    }
                    xs2Var = this;
                    i30 = i8;
                    i31 = i7;
                    wu3Var4 = wu3Var;
                    i40 = i41 + 1;
                    i34 = i6;
                    sparseArray17 = sparseArray19;
                    iArr4 = iArr;
                    sparseArray8 = sparseArray2;
                    i32 = i9;
                }
                int i45 = i34;
                SparseArray sparseArray21 = sparseArray8;
                int i46 = i31;
                wu3 wu3Var6 = wu3Var4;
                int i47 = i30;
                int i48 = i32;
                int[] iArr6 = iArr4;
                if (wu3Var6.b) {
                    int i49 = wu3Var6.e;
                    if (i49 == 3) {
                        i5 = iArr5[wu3Var6.g];
                    } else if (i49 == 2) {
                        i5 = iArr6[wu3Var6.h];
                    } else {
                        i5 = iArr3[wu3Var6.i];
                    }
                    paint = paint6;
                    paint.setColor(i5);
                    sparseArray = sparseArray7;
                    i3 = i35;
                    i4 = i37;
                    arrayList = arrayList2;
                    canvas.drawRect(i47, i46, i36, i38, paint);
                } else {
                    sparseArray = sparseArray7;
                    i3 = i35;
                    i4 = i37;
                    arrayList = arrayList2;
                    paint = paint6;
                }
                Bitmap createBitmap2 = Bitmap.createBitmap((Bitmap) this.h, i47, i46, i48, i45);
                float f24 = i4;
                float f25 = i47 / f24;
                float f26 = i46;
                float f27 = i3;
                arrayList.add(new v63(null, null, null, createBitmap2, f26 / f27, 0, 0, f25, 0, Integer.MIN_VALUE, -3.4028235E38f, i48 / f24, i45 / f27, false, -16777216, Integer.MIN_VALUE, 0.0f, 0));
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                xs2Var = this;
                paint6 = paint;
                sparseArray7 = sparseArray;
                i27 = i3;
                i28 = i4;
                arrayList2 = arrayList;
                sparseArray14 = sparseArray15;
                sparseArray6 = sparseArray16;
                sparseArray4 = sparseArray18;
                sparseArray8 = sparseArray21;
                i29 = i39 + 1;
                tu3Var = tu3Var2;
            }
            y63Var = new y63(-9223372036854775807L, -9223372036854775807L, arrayList2);
        }
        uv2Var.accept(y63Var);
    }

    public final void n(boolean z) {
        HashMap hashMap;
        AtomicReference atomicReference = (AtomicReference) this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap((HashMap) this.a);
        }
        i(hashMap, z);
    }

    @Override
    public final int r() {
        return 2;
    }

    @Override
    public final void reset() {
        yu3 yu3Var = (yu3) this.f;
        yu3Var.c.clear();
        yu3Var.d.clear();
        yu3Var.e.clear();
        yu3Var.f.clear();
        yu3Var.g.clear();
        yu3Var.h = null;
        yu3Var.i = null;
    }

    public final void s() {
        boolean z;
        HashMap hashMap = (HashMap) this.b;
        HashMap hashMap2 = (HashMap) this.c;
        for (fs2 fs2Var : ((HashMap) this.a).keySet()) {
            for (ah3 ah3Var : fs2Var.c) {
                if (ah3Var.b == 2) {
                    z = true;
                } else {
                    z = false;
                }
                r89 r89Var = ah3Var.a;
                if (z && !hashMap2.containsKey(r89Var)) {
                    Set set = Collections.EMPTY_SET;
                    ?? obj = new Object();
                    obj.b = null;
                    obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    obj.a.addAll(set);
                    hashMap2.put(r89Var, obj);
                } else if (hashMap.containsKey(r89Var)) {
                    continue;
                } else {
                    byte b = ah3Var.b;
                    if (b != 1) {
                        if (b != 2) {
                            hashMap.put(r89Var, new s18(s18.c, s18.d));
                        }
                    } else {
                        throw new RuntimeException("Unsatisfied dependency for component " + fs2Var + ": " + r89Var);
                    }
                }
            }
        }
    }

    public final ArrayList t(ArrayList arrayList) {
        HashMap hashMap = (HashMap) this.b;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            fs2 fs2Var = (fs2) obj;
            if (!fs2Var.e) {
                g59 g59Var = (g59) ((HashMap) this.a).get(fs2Var);
                for (r89 r89Var : fs2Var.b) {
                    if (!hashMap.containsKey(r89Var)) {
                        hashMap.put(r89Var, g59Var);
                    } else {
                        arrayList2.add(new dc2((s18) ((g59) hashMap.get(r89Var)), g59Var, (byte) 23));
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList u() {
        HashMap hashMap = (HashMap) this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : ((HashMap) this.a).entrySet()) {
            fs2 fs2Var = (fs2) entry.getKey();
            if (fs2Var.e) {
                g59 g59Var = (g59) entry.getValue();
                for (r89 r89Var : fs2Var.b) {
                    if (!hashMap2.containsKey(r89Var)) {
                        hashMap2.put(r89Var, new HashSet());
                    }
                    ((Set) hashMap2.get(r89Var)).add(g59Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (!hashMap.containsKey(entry2.getKey())) {
                ?? obj = new Object();
                obj.b = null;
                obj.a = Collections.newSetFromMap(new ConcurrentHashMap());
                obj.a.addAll((Set) ((Collection) entry2.getValue()));
                hashMap.put((r89) entry2.getKey(), obj);
            } else {
                d86 d86Var = (d86) hashMap.get(entry2.getKey());
                for (g59 g59Var2 : (Set) entry2.getValue()) {
                    arrayList.add(new dc2(d86Var, g59Var2, (byte) 24));
                }
            }
        }
        return arrayList;
    }

    public xs2(String str, rg4 rg4Var, j37 j37Var) {
        this.d = new hl4(this, false);
        this.e = new hl4(this, true);
        this.f = new kq7((byte) 3);
        this.h = new AtomicMarkableReference(null, false);
        this.c = str;
        this.a = new tl7(rg4Var);
        this.b = j37Var;
    }

    public xs2(Context context, iwb iwbVar) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        Paint paint = new Paint();
        this.c = paint;
        this.f = new Paint();
        this.h = new SparseArray();
        this.a = new HashMap();
        textPaint.setTextSize(bm.M(12.0f));
        textPaint.setColor(-1);
        textPaint.setTypeface(bm.o());
        Drawable mutate = context.getDrawable(2131232575).mutate();
        this.d = mutate;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        Drawable mutate2 = context.getDrawable(2131231190).mutate();
        this.e = mutate2;
        mutate2.setBounds(0, 0, (int) (mutate2.getIntrinsicWidth() * 0.7f), (int) (mutate2.getIntrinsicHeight() * 0.7f));
        paint.setColor(nwb.w0(nwb.Ai, iwbVar));
    }
}
