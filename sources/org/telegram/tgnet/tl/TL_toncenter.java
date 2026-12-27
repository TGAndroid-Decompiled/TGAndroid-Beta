package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public class TL_toncenter {

    public static class onrampBaseCurrencies extends TLObject {
        public ArrayList<String> currencies = new ArrayList<>();

        public static onrampBaseCurrencies TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            if (i != 481674261) {
                return (onrampBaseCurrencies) TLObject.TLdeserialize(onrampBaseCurrencies.class, (TLObject) null, inputSerializedData, i, z);
            }
            onrampBaseCurrencies onrampbasecurrencies = new onrampBaseCurrencies();
            onrampbasecurrencies.readParams(inputSerializedData, z);
            return onrampbasecurrencies;
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.currencies = Vector.deserializeString(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            Vector.serializeString(outputSerializedData, this.currencies);
        }
    }
}
