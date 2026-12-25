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
public final class zpc extends tn9 {
    public final Context c;
    public boolean r;
    public boolean s;
    public int x;
    public final aqc y;
    public final SparseArray d = new SparseArray();
    public final ArrayList e = new ArrayList();
    public final SparseArray f = new SparseArray();
    public final HashMap h = new HashMap();
    public final ArrayList n = new ArrayList();
    public int w = 5;

    public zpc(aqc aqcVar, Context context) {
        this.y = aqcVar;
        this.c = context;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        if (vo9Var.f == 5) {
            return true;
        }
        return false;
    }

    public final void E(int r19, android.view.View r20, boolean r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpc.E(int, android.view.View, boolean):void");
    }

    public final void F(org.telegram.tgnet.TLRPC.StickerSetCovered r9, android.widget.FrameLayout r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpc.F(org.telegram.tgnet.TLRPC$StickerSetCovered, android.widget.FrameLayout):void");
    }

    public final void G() {
        int i;
        int i2;
        aqc aqcVar = this.y;
        int measuredWidth = aqcVar.getMeasuredWidth();
        int i3 = 0;
        if (measuredWidth != 0) {
            int max = Math.max(5, measuredWidth / cn.M(72.0f));
            this.w = max;
            rpc rpcVar = aqcVar.r;
            if (rpcVar.J != max) {
                rpcVar.x1(max);
                aqcVar.N = false;
            }
        }
        if (aqcVar.N) {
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
        i57 e0 = i57.e0(aqcVar.a);
        ArrayList arrayList2 = new ArrayList(e0.w0[0]);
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
            aqcVar.N = true;
            aqcVar.O = e0.a0();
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
    public final void t(vo9 vo9Var, int i) {
        int i2 = vo9Var.f;
        View view = vo9Var.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return;
                        }
                    } else {
                        ((rh5) view).setText(uo6.M0(2131747329, null));
                        return;
                    }
                }
                E(i, view, false);
                return;
            }
            ((s94) view).setHeight(cn.M(82.0f));
            return;
        }
        ((nlb) view).d((TLRPC.Document) this.d.get(i), null, this.f.get(i), null, false, false);
    }

    @Override
    public final void w(vo9 vo9Var, int i, List list) {
        if (list.contains(0)) {
            int i2 = vo9Var.f;
            if (i2 != 2 && i2 != 5) {
                return;
            }
            E(i, vo9Var.a, true);
            return;
        }
        t(vo9Var, i);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        qg4 qg4Var;
        aqc aqcVar = this.y;
        z6c z6cVar = aqcVar.T;
        Context context = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                qg4Var = null;
                            } else {
                                qg4 qg4Var2 = new qg4(context, z6cVar);
                                qg4Var2.setAddOnClickListener(new View.OnClickListener(this) {
                                    public final zpc b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void onClick(View view) {
                                        byte b = r2;
                                        zpc zpcVar = this.b;
                                        switch (b) {
                                            case 0:
                                                ug4 ug4Var = (ug4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet = ug4Var.getStickerSet();
                                                aqc aqcVar2 = zpcVar.y;
                                                LongSparseArray longSparseArray = aqcVar2.d;
                                                LongSparseArray longSparseArray2 = aqcVar2.e;
                                                if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                                    if (ug4Var.r) {
                                                        longSparseArray2.put(stickerSet.set.id, stickerSet);
                                                        aqcVar2.b.h(stickerSet);
                                                        return;
                                                    }
                                                    zpcVar.F(stickerSet, ug4Var);
                                                    return;
                                                }
                                                return;
                                            default:
                                                qg4 qg4Var3 = (qg4) view.getParent();
                                                TLRPC.StickerSetCovered stickerSet2 = qg4Var3.getStickerSet();
                                                aqc aqcVar3 = zpcVar.y;
                                                LongSparseArray longSparseArray3 = aqcVar3.d;
                                                LongSparseArray longSparseArray4 = aqcVar3.e;
                                                if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                                    if (qg4Var3.w) {
                                                        longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                                        aqcVar3.b.h(stickerSet2);
                                                        return;
                                                    }
                                                    zpcVar.F(stickerSet2, qg4Var3);
                                                    return;
                                                }
                                                return;
                                        }
                                    }
                                });
                                qg4Var2.getImageView().setLayerNum(3);
                                qg4Var = qg4Var2;
                            }
                        } else {
                            qg4Var = new rh5(context, z6cVar);
                        }
                    } else {
                        qg4Var = new View(context);
                    }
                } else {
                    ug4 ug4Var = new ug4(17, aqcVar.T, this.c, true, true);
                    ug4Var.setAddOnClickListener(new View.OnClickListener(this) {
                        public final zpc b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            zpc zpcVar = this.b;
                            switch (b) {
                                case 0:
                                    ug4 ug4Var2 = (ug4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet = ug4Var2.getStickerSet();
                                    aqc aqcVar2 = zpcVar.y;
                                    LongSparseArray longSparseArray = aqcVar2.d;
                                    LongSparseArray longSparseArray2 = aqcVar2.e;
                                    if (longSparseArray.indexOfKey(stickerSet.set.id) < 0 && longSparseArray2.indexOfKey(stickerSet.set.id) < 0) {
                                        if (ug4Var2.r) {
                                            longSparseArray2.put(stickerSet.set.id, stickerSet);
                                            aqcVar2.b.h(stickerSet);
                                            return;
                                        }
                                        zpcVar.F(stickerSet, ug4Var2);
                                        return;
                                    }
                                    return;
                                default:
                                    qg4 qg4Var3 = (qg4) view.getParent();
                                    TLRPC.StickerSetCovered stickerSet2 = qg4Var3.getStickerSet();
                                    aqc aqcVar3 = zpcVar.y;
                                    LongSparseArray longSparseArray3 = aqcVar3.d;
                                    LongSparseArray longSparseArray4 = aqcVar3.e;
                                    if (longSparseArray3.indexOfKey(stickerSet2.set.id) < 0 && longSparseArray4.indexOfKey(stickerSet2.set.id) < 0) {
                                        if (qg4Var3.w) {
                                            longSparseArray4.put(stickerSet2.set.id, stickerSet2);
                                            aqcVar3.b.h(stickerSet2);
                                            return;
                                        }
                                        zpcVar.F(stickerSet2, qg4Var3);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    qg4Var = ug4Var;
                }
            } else {
                qg4Var = new s94(context);
            }
        } else {
            e94 e94Var = new e94(context, false, z6cVar, (byte) 3);
            e94Var.getImageView().l0(3);
            qg4Var = e94Var;
        }
        return new vo9(qg4Var);
    }
}
