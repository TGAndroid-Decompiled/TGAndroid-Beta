package defpackage;

import android.content.Context;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class zbc extends kc9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final acc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public zbc(acc accVar, Context context) {
        this.y = accVar;
        this.c = context;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (od9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zbc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zbc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        acc accVar = this.y;
        int measuredWidth = accVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / ol.M(72.0f));
            this.w = max;
            rbc rbcVar = accVar.r;
            if (rbcVar.J != max) {
                rbcVar.x1(max);
                accVar.K = false;
            }
        }
        if (accVar.K) {
            return;
        }
        SparseArray sparseArray = this.d;
        sparseArray.clear();
        SparseArray sparseArray2 = this.f;
        sparseArray2.clear();
        HashMap hashMap = this.h;
        hashMap.clear();
        ArrayList arrayList = this.e;
        arrayList.clear();
        this.x = 0;
        gw6 d0 = gw6.d0(accVar.a);
        ArrayList arrayList2 = new ArrayList(d0.t0[0]);
        int size = arrayList2.size();
        arrayList2.addAll(this.n);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int i6 = 1;
            if (i4 >= arrayList2.size()) {
                break;
            }
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i4);
            if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                if (i4 == size) {
                    int i7 = this.x;
                    this.x = i7 + 1;
                    sparseArray.put(i7, -1);
                }
                arrayList.add(stickerSetCovered);
                sparseArray2.put(this.x, stickerSetCovered);
                hashMap.put(stickerSetCovered, Integer.valueOf(this.x));
                int i8 = this.x;
                this.x = i8 + 1;
                int i9 = i5 + 1;
                sparseArray.put(i8, Integer.valueOf(i5));
                if (!stickerSetCovered.covers.isEmpty()) {
                    i6 = (int) Math.ceil(stickerSetCovered.covers.size() / this.w);
                    for (int i10 = i3; i10 < stickerSetCovered.covers.size(); i10++) {
                        sparseArray.put(this.x + i10, stickerSetCovered.covers.get(i10));
                    }
                } else {
                    sparseArray.put(this.x, stickerSetCovered.cover);
                }
                int i11 = 0;
                while (true) {
                    i = this.w * i6;
                    i2 = this.x;
                    if (i11 >= i) {
                        break;
                    }
                    sparseArray2.put(i2 + i11, stickerSetCovered);
                    i11++;
                }
                this.x = i + i2;
                i5 = i9;
            }
            i4++;
            i3 = 0;
        }
        if (this.x != 0) {
            accVar.K = true;
            accVar.L = d0.Z();
        }
        f();
    }

    @Override
    public final int b() {
        return this.x + 1;
    }

    @Override
    public final int d(int i) {
        if (i == this.x) {
            return 3;
        }
        Object obj = this.d.get(i);
        if (obj != null) {
            if (obj instanceof TLRPC.Document) {
                return 0;
            }
            if (obj.equals(-1)) {
                return 4;
            }
            return 2;
        }
        return 1;
    }

    @Override
    public final void t(od9 od9Var, int i) {
        int i2 = od9Var.f;
        View view = od9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((g95) view).setText(of6.M0(2131747478, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((w44) view).setHeight(ol.M(82.0f));
            return;
        }
        ((q8b) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(od9 od9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = od9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, od9Var.a, true);
            return;
        }
        t(od9Var, i);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        db4 db4Var;
        acc accVar = this.y;
        rtb rtbVar = accVar.Q;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                db4Var = null;
                            } else {
                                db4 db4Var2 = new db4(context, rtbVar);
                                db4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final zbc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        zbc zbcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                hb4 hb4Var = (hb4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = hb4Var.getStickerSet();
                                                acc accVar2 = zbcVar.y;
                                                LongSparseArray longSparseArray = accVar2.d;
                                                LongSparseArray longSparseArray2 = accVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (hb4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        accVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    zbcVar.F(stickerSet, hb4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                db4 db4Var3 = (db4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = db4Var3.getStickerSet();
                                                acc accVar3 = zbcVar.y;
                                                LongSparseArray longSparseArray3 = accVar3.d;
                                                LongSparseArray longSparseArray4 = accVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (db4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        accVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    zbcVar.F(stickerSet2, db4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                db4Var2.getImageView().setLayerNum(3);
                                db4Var = db4Var2;
                            }
                        } else {
                            db4Var = new g95(context, rtbVar);
                        }
                    } else {
                        db4Var = new View(context);
                    }
                } else {
                    hb4 hb4Var = new hb4(17, accVar.Q, this.c, true, true);
                    hb4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final zbc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            zbc zbcVar = this.b;
                            switch (b) {
                                case 0:
                                    hb4 hb4Var2 = (hb4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = hb4Var2.getStickerSet();
                                    acc accVar2 = zbcVar.y;
                                    LongSparseArray longSparseArray = accVar2.d;
                                    LongSparseArray longSparseArray2 = accVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (hb4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            accVar2.b.h(stickerSet);
                                            return;
                                        }
                                        zbcVar.F(stickerSet, hb4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    db4 db4Var3 = (db4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = db4Var3.getStickerSet();
                                    acc accVar3 = zbcVar.y;
                                    LongSparseArray longSparseArray3 = accVar3.d;
                                    LongSparseArray longSparseArray4 = accVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (db4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            accVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        zbcVar.F(stickerSet2, db4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    db4Var = hb4Var;
                }
            } else {
                db4Var = new w44(context);
            }
        } else {
            i44 i44Var = new i44(context, false, rtbVar, (byte) 3);
            i44Var.getImageView().m0(3);
            db4Var = i44Var;
        }
        return new od9(db4Var);
    }
}
