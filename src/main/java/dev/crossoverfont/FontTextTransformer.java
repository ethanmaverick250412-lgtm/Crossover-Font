
package dev.crossoverfont;

import java.util.Locale;

public final class FontTextTransformer {

    private static final String ASCII =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    private static final String RANKED =
        "𝘼𝘽𝘾𝘿𝙀𝙁𝙂𝙃𝙄𝙅𝙆𝙇𝙈𝙉𝙊𝙋𝙌𝙍𝙎𝙏𝙐𝙑𝙒𝙓𝙔𝙕" +
        "𝙖𝙗𝙘𝙙𝙚𝙛𝙜𝙝𝙞𝙟𝙠𝙡𝙢𝙣𝙤𝙥𝙦𝙧𝙨𝙩𝙪𝙫𝙬𝙭𝙮𝙯" +
        "𝟬𝟭𝟮𝟯𝟰𝟱𝟲𝟳𝟴𝟵";

    private static final String INFERNO =
        "ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺ" +
        "ａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚ" +
        "０１２３４５６７８９";

    private static final String CYBER =
        "𝙰𝙱𝙲𝙳𝙴𝙵𝙶𝙷𝙸𝙹𝙺𝙻𝙼𝙽𝙾𝙿𝚀𝚁𝚂𝚃𝚄𝚅𝚆𝚇𝚈𝚉" +
        "𝚊𝚋𝚌𝚍𝚎𝚏𝚐𝚑𝚒𝚓𝚔𝚕𝚖𝚗𝚘𝚙𝚚𝚛𝚜𝚝𝚞𝚟𝚠𝚡𝚢𝚣" +
        "𝟶𝟷𝟸𝟹𝟺𝟻𝟼𝟽𝟾𝟿";

    private static final String GOTHIC =
        "𝔄𝔅ℭ𝔇𝔈𝔉𝔊ℌℑ𝔍𝔎𝔏𝔐𝔑𝔒𝔓𝔔ℜ𝔖𝔗𝔘𝔙𝔚𝔛𝔜ℨ" +
        "𝔞𝔟𝔠𝔡𝔢𝔣𝔤𝔥𝔦𝔧𝔨𝔩𝔪𝔫𝔬𝔭𝔮𝔯𝔰𝔱𝔲𝔳𝔴𝔵𝔶𝔷" +
        "0123456789";

    private FontTextTransformer() {}

    public static String transform(String input, FontStyle style) {
        if (input == null || style == null ||
            style == FontStyle.VANILLA) return input;

        if (style == FontStyle.RUNIC) return toRunic(input);

        int[] source = ASCII.codePoints().toArray();
        int[] target = switch (style) {
            case RANKED -> RANKED.codePoints().toArray();
            case ROYAL -> range(0x1D49C, 0x1D4B5,
                                0x1D4B6, 0x1D4CF,
                                0x30, 0x39);
            case INFERNO -> INFERNO.codePoints().toArray();
            case FROSTBITE -> range(0x1D538, 0x1D551,
                                    0x1D552, 0x1D56B,
                                    0x1D7D8, 0x1D7E1);
            case CYBER -> CYBER.codePoints().toArray();
            case GOTHIC -> GOTHIC.codePoints().toArray();
            default -> source;
        };

        if (source.length != target.length) return input;

        StringBuilder result = new StringBuilder();

        input.codePoints().forEach(cp -> {
            int index = indexOf(source, cp);
            result.appendCodePoint(index >= 0 ? target[index] : cp);
        });

        return result.toString();
    }

    private static int[] range(
        int upperStart, int upperEnd,
        int lowerStart, int lowerEnd,
        int digitStart, int digitEnd
    ) {
        int[] result = new int[62];
        int index = 0;

        for (int cp = upperStart; cp <= upperEnd; cp++)
            result[index++] = cp;

        for (int cp = lowerStart; cp <= lowerEnd; cp++)
            result[index++] = cp;

        for (int cp = digitStart; cp <= digitEnd; cp++)
            result[index++] = cp;

        return result;
    }

    private static int indexOf(int[] values, int value) {
        for (int i = 0; i < values.length; i++) {
            if (values[i] == value) return i;
        }
        return -1;
    }

    private static String toRunic(String input) {
        String upper = input.toUpperCase(Locale.ROOT);
        StringBuilder result = new StringBuilder();

        upper.codePoints().forEach(cp ->
            result.appendCodePoint(switch (cp) {
                case 'A' -> 0x16A8;
                case 'B' -> 0x16D2;
                case 'C', 'K', 'Q' -> 0x16B2;
                case 'D' -> 0x16DE;
                case 'E' -> 0x16D6;
                case 'F' -> 0x16A0;
                case 'G' -> 0x16B7;
                case 'H' -> 0x16BA;
                case 'I' -> 0x16C1;
                case 'J', 'Y' -> 0x16C3;
                case 'L' -> 0x16DA;
                case 'M' -> 0x16D7;
                case 'N' -> 0x16BE;
                case 'O' -> 0x16DF;
                case 'P' -> 0x16C8;
                case 'R' -> 0x16B1;
                case 'S' -> 0x16CA;
                case 'T' -> 0x16CF;
                case 'U', 'V', 'W' -> 0x16A2;
                case 'X', 'Z' -> 0x16C9;
                default -> cp;
            })
        );

        return result.toString();
    }
}
