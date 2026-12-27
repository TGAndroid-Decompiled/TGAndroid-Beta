package defpackage;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
public final class wc0 {
    public final long a;

    public wc0(long j) {
        this.a = j;
    }

    public static wc0 a(BufferedReader bufferedReader) {
        wc0 wc0Var;
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        wc0Var = new wc0(Long.parseLong(jsonReader.nextString()));
                    } else {
                        wc0Var = new wc0(jsonReader.nextLong());
                    }
                    return wc0Var;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } finally {
            jsonReader.close();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wc0) && this.a == ((wc0) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        return 1000003 ^ ((int) ((j >>> 32) ^ j));
    }

    public final String toString() {
        return qz6.q(new StringBuilder("LogResponse{nextRequestWaitMillis="), this.a, "}");
    }
}
