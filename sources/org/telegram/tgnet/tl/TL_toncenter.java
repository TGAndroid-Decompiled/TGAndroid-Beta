package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public class TL_toncenter {

    public static class apiResponse extends TLObject {
        public static final int constructor = -1399980519;
        public TLRPC.TL_dataJSON response;

        public static apiResponse TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            apiResponse apiresponse;
            if (-1399980519 != i) {
                apiresponse = null;
            } else {
                apiresponse = new apiResponse();
            }
            return (apiResponse) TLObject.TLdeserialize(apiResponse.class, apiresponse, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.response = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1399980519);
            this.response.serializeToStream(outputSerializedData);
        }
    }

    public static class onrampAvailability extends TLObject {
        public static final int constructor = -104314509;
        public boolean allowed;
        public boolean buy_allowed;
        public String country_code;
        public int flags;
        public ArrayList<onrampMethodAvailability> methods = new ArrayList<>();
        public String state;

        public static onrampAvailability TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            onrampAvailability onrampavailability;
            if (-104314509 != i) {
                onrampavailability = null;
            } else {
                onrampavailability = new onrampAvailability();
            }
            return (onrampAvailability) TLObject.TLdeserialize(onrampAvailability.class, onrampavailability, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.allowed = TLObject.hasFlag(readInt32, 1);
            this.buy_allowed = TLObject.hasFlag(this.flags, 2);
            this.country_code = inputSerializedData.readString(z);
            if (TLObject.hasFlag(this.flags, 4)) {
                this.state = inputSerializedData.readString(z);
            }
            this.methods = Vector.deserialize(inputSerializedData, new y1c((byte) 17), z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-104314509);
            boolean z = true;
            int flag = TLObject.setFlag(this.flags, 1, this.allowed);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.buy_allowed);
            this.flags = flag2;
            if (this.state == null) {
                z = false;
            }
            int flag3 = TLObject.setFlag(flag2, 4, z);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.country_code);
            String str = this.state;
            if (str != null) {
                outputSerializedData.writeString(str);
            }
            Vector.serialize(outputSerializedData, this.methods);
        }
    }

    public static class onrampBaseCurrencies extends TLObject {
        public ArrayList<String> currencies = new ArrayList<>();

        public static onrampBaseCurrencies TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            if (i != 481674261) {
                return (onrampBaseCurrencies) TLObject.TLdeserialize(onrampBaseCurrencies.class, null, inputSerializedData, i, z);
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

    public static class onrampLimits extends TLObject {
        public static final int constructor = 2078435198;
        public String base_currency;
        public String base_max_amount;
        public String base_min_amount;
        public String crypto_max_amount;
        public String crypto_min_amount;
        public String payment_method;

        public static onrampLimits TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            onrampLimits onramplimits;
            if (2078435198 != i) {
                onramplimits = null;
            } else {
                onramplimits = new onrampLimits();
            }
            return (onrampLimits) TLObject.TLdeserialize(onrampLimits.class, onramplimits, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.base_currency = inputSerializedData.readString(z);
            this.base_min_amount = inputSerializedData.readString(z);
            this.base_max_amount = inputSerializedData.readString(z);
            this.crypto_min_amount = inputSerializedData.readString(z);
            this.crypto_max_amount = inputSerializedData.readString(z);
            this.payment_method = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2078435198);
            outputSerializedData.writeString(this.base_currency);
            outputSerializedData.writeString(this.base_min_amount);
            outputSerializedData.writeString(this.base_max_amount);
            outputSerializedData.writeString(this.crypto_min_amount);
            outputSerializedData.writeString(this.crypto_max_amount);
            outputSerializedData.writeString(this.payment_method);
        }
    }

    public static class onrampMethodAvailability extends TLObject {
        public static final int constructor = -1631009112;
        public boolean available;
        public int flags;
        public String payment_method;

        public static onrampMethodAvailability TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            onrampMethodAvailability onrampmethodavailability;
            if (-1631009112 != i) {
                onrampmethodavailability = null;
            } else {
                onrampmethodavailability = new onrampMethodAvailability();
            }
            return (onrampMethodAvailability) TLObject.TLdeserialize(onrampMethodAvailability.class, onrampmethodavailability, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.available = TLObject.hasFlag(readInt32, 1);
            this.payment_method = inputSerializedData.readString(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-1631009112);
            int flag = TLObject.setFlag(this.flags, 1, this.available);
            this.flags = flag;
            outputSerializedData.writeInt32(flag);
            outputSerializedData.writeString(this.payment_method);
        }
    }

    public static class onrampProviderInfo extends TLObject {
        public static final int constructor = 230847874;
        public ArrayList<String> crypto_currencies = new ArrayList<>();
        public int flags;
        public String id;
        public String name;
        public boolean supports_base_currencies;
        public boolean supports_limits;
        public boolean supports_quote;

        public static onrampProviderInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            onrampProviderInfo onrampproviderinfo;
            if (230847874 != i) {
                onrampproviderinfo = null;
            } else {
                onrampproviderinfo = new onrampProviderInfo();
            }
            return (onrampProviderInfo) TLObject.TLdeserialize(onrampProviderInfo.class, onrampproviderinfo, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            int readInt32 = inputSerializedData.readInt32(z);
            this.flags = readInt32;
            this.supports_base_currencies = TLObject.hasFlag(readInt32, 1);
            this.supports_limits = TLObject.hasFlag(this.flags, 2);
            this.supports_quote = TLObject.hasFlag(this.flags, 4);
            this.id = inputSerializedData.readString(z);
            this.name = inputSerializedData.readString(z);
            this.crypto_currencies = Vector.deserializeString(inputSerializedData, z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(230847874);
            int flag = TLObject.setFlag(this.flags, 1, this.supports_base_currencies);
            this.flags = flag;
            int flag2 = TLObject.setFlag(flag, 2, this.supports_limits);
            this.flags = flag2;
            int flag3 = TLObject.setFlag(flag2, 4, this.supports_quote);
            this.flags = flag3;
            outputSerializedData.writeInt32(flag3);
            outputSerializedData.writeString(this.id);
            outputSerializedData.writeString(this.name);
            Vector.serializeString(outputSerializedData, this.crypto_currencies);
        }
    }

    public static class onrampQuote extends TLObject {
        public static final int constructor = 2055213545;
        public String base_amount;
        public String base_currency;
        public String crypto_amount;
        public String crypto_currency;
        public String crypto_price;
        public int expires_date;
        public String extra_fee_amount;
        public String fee_amount;
        public String network_fee_amount;
        public String payment_method;
        public String total_amount;

        public static onrampQuote TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            onrampQuote onrampquote;
            if (2055213545 != i) {
                onrampquote = null;
            } else {
                onrampquote = new onrampQuote();
            }
            return (onrampQuote) TLObject.TLdeserialize(onrampQuote.class, onrampquote, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.base_currency = inputSerializedData.readString(z);
            this.base_amount = inputSerializedData.readString(z);
            this.crypto_currency = inputSerializedData.readString(z);
            this.crypto_amount = inputSerializedData.readString(z);
            this.crypto_price = inputSerializedData.readString(z);
            this.fee_amount = inputSerializedData.readString(z);
            this.extra_fee_amount = inputSerializedData.readString(z);
            this.network_fee_amount = inputSerializedData.readString(z);
            this.total_amount = inputSerializedData.readString(z);
            this.payment_method = inputSerializedData.readString(z);
            this.expires_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(2055213545);
            outputSerializedData.writeString(this.base_currency);
            outputSerializedData.writeString(this.base_amount);
            outputSerializedData.writeString(this.crypto_currency);
            outputSerializedData.writeString(this.crypto_amount);
            outputSerializedData.writeString(this.crypto_price);
            outputSerializedData.writeString(this.fee_amount);
            outputSerializedData.writeString(this.extra_fee_amount);
            outputSerializedData.writeString(this.network_fee_amount);
            outputSerializedData.writeString(this.total_amount);
            outputSerializedData.writeString(this.payment_method);
            outputSerializedData.writeInt32(this.expires_date);
        }
    }

    public static class onrampSession extends TLObject {
        public static final int constructor = -773575132;
        public int expires_date;
        public String provider;
        public String session_id;
        public String url;

        public static onrampSession TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            onrampSession onrampsession;
            if (-773575132 != i) {
                onrampsession = null;
            } else {
                onrampsession = new onrampSession();
            }
            return (onrampSession) TLObject.TLdeserialize(onrampSession.class, onrampsession, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.provider = inputSerializedData.readString(z);
            this.session_id = inputSerializedData.readString(z);
            this.url = inputSerializedData.readString(z);
            this.expires_date = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(-773575132);
            outputSerializedData.writeString(this.provider);
            outputSerializedData.writeString(this.session_id);
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeInt32(this.expires_date);
        }
    }

    public static class streamingUrl extends TLObject {
        public static final int constructor = 428373505;
        public int expires;
        public String url;

        public static streamingUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
            streamingUrl streamingurl;
            if (428373505 != i) {
                streamingurl = null;
            } else {
                streamingurl = new streamingUrl();
            }
            return (streamingUrl) TLObject.TLdeserialize(streamingUrl.class, streamingurl, inputSerializedData, i, z);
        }

        @Override
        public void readParams(InputSerializedData inputSerializedData, boolean z) {
            this.url = inputSerializedData.readString(z);
            this.expires = inputSerializedData.readInt32(z);
        }

        @Override
        public void serializeToStream(OutputSerializedData outputSerializedData) {
            outputSerializedData.writeInt32(428373505);
            outputSerializedData.writeString(this.url);
            outputSerializedData.writeInt32(this.expires);
        }
    }
}
