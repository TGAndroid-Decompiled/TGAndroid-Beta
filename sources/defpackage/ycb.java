package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
public abstract class ycb extends View {
    public static final int a = 0;

    public static void a(int i, zab zabVar) {
        ucb ucbVar;
        if (zabVar != null) {
            try {
                String string = ye7.t1(i).Y3.getString("story_privacy2", null);
                if (string == null) {
                    ucbVar = new ucb();
                } else {
                    SerializedData serializedData = new SerializedData(Utilities.v(string));
                    ucbVar = b(serializedData);
                    serializedData.cleanup();
                    if (ucbVar.f.isEmpty() && ucbVar.b.isEmpty()) {
                        ucbVar = new ucb();
                    } else {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(ucbVar.c);
                        for (ArrayList arrayList : ucbVar.d.values()) {
                            hashSet.addAll(arrayList);
                        }
                        if (!hashSet.isEmpty()) {
                            nh7 a0 = nh7.a0(i);
                            a0.a.c(new p59(a0, hashSet, i, (byte) 20));
                        }
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
                ucbVar = new ucb();
            }
            zabVar.E0 = ucbVar;
            zabVar.F0.clear();
            zabVar.F0.addAll(zabVar.E0.b);
            if (aec.h(i).p()) {
                zabVar.I0 = ye7.t1(i).Y3.getInt("story_period", 86400);
            } else {
                zabVar.I0 = 86400;
            }
        }
    }

    public static ucb b(SerializedData serializedData) {
        boolean z = true;
        int readInt32 = serializedData.readInt32(true);
        if (serializedData.readInt32(true) == 481674261) {
            int readInt322 = serializedData.readInt32(true);
            ArrayList arrayList = new ArrayList(readInt322);
            for (int i = 0; i < readInt322; i++) {
                arrayList.add(TLRPC.InputUser.TLdeserialize(serializedData, serializedData.readInt32(true), true));
            }
            if (serializedData.readInt32(true) == 481674261) {
                int readInt323 = serializedData.readInt32(true);
                ArrayList arrayList2 = new ArrayList(readInt323);
                for (int i2 = 0; i2 < readInt323; i2++) {
                    arrayList2.add(Long.valueOf(serializedData.readInt64(true)));
                }
                if (serializedData.readInt32(true) == 481674261) {
                    int readInt324 = serializedData.readInt32(true);
                    HashMap hashMap = new HashMap();
                    int i3 = 0;
                    while (i3 < readInt324) {
                        long readInt64 = serializedData.readInt64(z);
                        if (serializedData.readInt32(z) == 481674261) {
                            int readInt325 = serializedData.readInt32(z);
                            ArrayList arrayList3 = new ArrayList(readInt325);
                            int i4 = 0;
                            while (i4 < readInt325) {
                                arrayList3.add(Long.valueOf(serializedData.readInt64(z)));
                                i4++;
                                z = true;
                            }
                            hashMap.put(Long.valueOf(readInt64), arrayList3);
                            i3++;
                            z = true;
                        } else {
                            qj4.k("wrong Vector magic in TL_StoryPrivacy (4)");
                            return null;
                        }
                    }
                    HashSet hashSet = new HashSet();
                    hashSet.addAll(arrayList2);
                    for (ArrayList arrayList4 : hashMap.values()) {
                        hashSet.addAll(arrayList4);
                    }
                    ucb ucbVar = new ucb(readInt32, arrayList, 0);
                    ArrayList arrayList5 = ucbVar.c;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList2);
                    HashMap hashMap2 = ucbVar.d;
                    hashMap2.clear();
                    hashMap2.putAll(hashMap);
                    return ucbVar;
                }
                qj4.k("wrong Vector magic in TL_StoryPrivacy (3)");
                return null;
            }
            qj4.k("wrong Vector magic in TL_StoryPrivacy (2)");
            return null;
        }
        qj4.k("wrong Vector magic in TL_StoryPrivacy");
        return null;
    }

    public static void c(SerializedData serializedData, ucb ucbVar) {
        int i = ucbVar.a;
        HashMap hashMap = ucbVar.d;
        ArrayList arrayList = ucbVar.c;
        serializedData.writeInt32(i);
        serializedData.writeInt32(481674261);
        ArrayList arrayList2 = ucbVar.e;
        serializedData.writeInt32(arrayList2.size());
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            ((TLRPC.InputUser) obj).serializeToStream(serializedData);
        }
        serializedData.writeInt32(481674261);
        serializedData.writeInt32(arrayList.size());
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            serializedData.writeInt64(((Long) obj2).longValue());
        }
        serializedData.writeInt32(481674261);
        serializedData.writeInt32(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            serializedData.writeInt64(((Long) entry.getKey()).longValue());
            serializedData.writeInt32(481674261);
            serializedData.writeInt32(((ArrayList) entry.getValue()).size());
            ArrayList arrayList3 = (ArrayList) entry.getValue();
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                serializedData.writeInt64(((Long) obj3).longValue());
            }
        }
    }
}
