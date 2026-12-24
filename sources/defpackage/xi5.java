package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xi5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public xi5(hj6 hj6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = hj6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        hia hiaVar = (hia) this.d;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = ((String) this.e).toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    for (int i3 = 0; i3 < arrayList5.get(i2).keyword.size(); i3++) {
                        String str = arrayList5.get(i2).keyword.get(i3);
                        if (lowerCase.equals(str)) {
                            arrayList3.add(Long.valueOf(arrayList5.get(i2).document_id));
                        } else if (lowerCase.contains(str) || str.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList5.get(i2).document_id));
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if ((arrayList2.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList6 = ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords;
                for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                    for (int i6 = 0; i6 < arrayList6.get(i5).keyword.size(); i6++) {
                        String str2 = arrayList6.get(i5).keyword.get(i6);
                        if (lowerCase.equals(str2)) {
                            arrayList3.add(Long.valueOf(arrayList6.get(i5).document_id));
                        } else if (lowerCase.contains(str2) || str2.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList6.get(i5).document_id));
                        }
                    }
                }
            }
        }
        arrayList3.addAll(arrayList4);
        hiaVar.a(arrayList3);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi5.run():void");
    }

    public xi5(it6 it6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = it6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public xi5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public xi5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public xi5(String str, ArrayList arrayList, ArrayList arrayList2, hia hiaVar) {
        this.a = (byte) 28;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = hiaVar;
    }
}
