package org.telegram.tgnet;

import java.util.ArrayList;
public class VectorLegacy {
    private VectorLegacy() {
    }

    public static ArrayList<Long> deserialize_IntAsLong(InputSerializedData inputSerializedData, boolean z) {
        ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
        ArrayList<Long> arrayList = new ArrayList<>(deserializeInt.size());
        int size = deserializeInt.size();
        int i = 0;
        while (i < size) {
            Integer num = deserializeInt.get(i);
            i++;
            arrayList.add(Long.valueOf(num.intValue()));
        }
        return arrayList;
    }

    public static ArrayList<ukc> deserialize_IntUserIdAsPeer(InputSerializedData inputSerializedData, boolean z) {
        ArrayList<Integer> deserializeInt = Vector.deserializeInt(inputSerializedData, z);
        ArrayList<ukc> arrayList = new ArrayList<>(deserializeInt.size());
        int size = deserializeInt.size();
        int i = 0;
        while (i < size) {
            Integer num = deserializeInt.get(i);
            i++;
            int intValue = num.intValue();
            ?? tLObject = new TLObject();
            tLObject.user_id = intValue;
            arrayList.add(tLObject);
        }
        return arrayList;
    }

    public static ArrayList<ukc> deserialize_LongUserIdAsPeer(InputSerializedData inputSerializedData, boolean z) {
        ArrayList<Long> deserializeLong = Vector.deserializeLong(inputSerializedData, z);
        ArrayList<ukc> arrayList = new ArrayList<>(deserializeLong.size());
        int size = deserializeLong.size();
        int i = 0;
        while (i < size) {
            Long l = deserializeLong.get(i);
            i++;
            long longValue = l.longValue();
            ?? tLObject = new TLObject();
            tLObject.user_id = longValue;
            arrayList.add(tLObject);
        }
        return arrayList;
    }

    public static void serialize_PeerAsIntUserId(OutputSerializedData outputSerializedData, ArrayList<ukc> arrayList) {
        outputSerializedData.writeInt32(481674261);
        int size = arrayList.size();
        outputSerializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            outputSerializedData.writeInt32((int) arrayList.get(i).user_id);
        }
    }

    public static void serialize_PeerAsLongUserId(OutputSerializedData outputSerializedData, ArrayList<ukc> arrayList) {
        outputSerializedData.writeInt32(481674261);
        int size = arrayList.size();
        outputSerializedData.writeInt32(size);
        for (int i = 0; i < size; i++) {
            outputSerializedData.writeInt64(arrayList.get(i).user_id);
        }
    }
}
