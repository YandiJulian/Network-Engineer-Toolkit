package com.yandiyulyan.nocassistantpro.fragments;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

import com.yandiyulyan.nocassistantpro.R;

public class ToolsFragment extends Fragment {

    EditText etIpAddress, etPrefix;
    Button btnCalculate;
    TextView tvResult;

    EditText etDistance, etConnector, etSplice;

    Button btnFiberCalculate;

    TextView tvFiberResult;

    TextView tvLearning;

    public ToolsFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_tools,
                container,
                false);

        etIpAddress = view.findViewById(R.id.etIpAddress);
        etPrefix = view.findViewById(R.id.etPrefix);
        btnCalculate = view.findViewById(R.id.btnCalculate);
        btnCalculate.setContentDescription(
                "Tombol Hitung IP Calculator");
        tvResult = view.findViewById(R.id.tvResult);
        etDistance = view.findViewById(R.id.etDistance);
        etConnector = view.findViewById(R.id.etConnector);
        etSplice = view.findViewById(R.id.etSplice);

        btnFiberCalculate =
                view.findViewById(R.id.btnFiberCalculate);
        btnFiberCalculate.setContentDescription(
                "Tombol Hitung Fiber Loss");

        tvFiberResult =
                view.findViewById(R.id.tvFiberResult);

        tvLearning =
                view.findViewById(R.id.tvLearning);

        tvLearning.setText(

                "OSI MODEL\n\n" +

                        "Layer 7 : Application\n" +
                        "Layer 6 : Presentation\n" +
                        "Layer 5 : Session\n" +
                        "Layer 4 : Transport\n" +
                        "Layer 3 : Network\n" +
                        "Layer 2 : Data Link\n" +
                        "Layer 1 : Physical\n\n" +

                        "COMMON PORTS\n\n" +

                        "HTTP  : 80\n" +
                        "HTTPS : 443\n" +
                        "SSH   : 22\n" +
                        "TELNET: 23\n" +
                        "FTP   : 21\n" +
                        "DNS   : 53\n" +
                        "SMTP  : 25\n" +
                        "POP3  : 110\n" +
                        "IMAP  : 143\n\n" +

                        "CIDR CHEAT SHEET\n\n" +

                        "/24 = 254 Hosts\n" +
                        "/25 = 126 Hosts\n" +
                        "/26 = 62 Hosts\n" +
                        "/27 = 30 Hosts\n" +
                        "/28 = 14 Hosts\n" +
                        "/29 = 6 Hosts\n" +
                        "/30 = 2 Hosts"

        );

        btnCalculate.setOnClickListener(v -> {

            String ip = etIpAddress.getText().toString();
            String prefixStr = etPrefix.getText().toString();

            if(TextUtils.isEmpty(ip) ||
                    TextUtils.isEmpty(prefixStr)){

                Toast.makeText(
                        getActivity(),
                        "Lengkapi data",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            int prefix = Integer.parseInt(prefixStr);

            String[] ipParts = ip.split("\\.");

            long ipLong =
                    (Long.parseLong(ipParts[0]) << 24) |
                            (Long.parseLong(ipParts[1]) << 16) |
                            (Long.parseLong(ipParts[2]) << 8) |
                            Long.parseLong(ipParts[3]);

            long mask =
                    0xFFFFFFFFL << (32 - prefix);

            long network =
                    ipLong & mask;

            long broadcast =
                    network | ~mask & 0xFFFFFFFFL;

            long firstHost =
                    network + 1;

            long lastHost =
                    broadcast - 1;

            long hosts =
                    (long)Math.pow(2, 32 - prefix) - 2;

            String subnetMask = getSubnetMask(prefix);

            tvResult.setText(
                    "IP Address : " + ip +

                            "\n\nPrefix : /" + prefix +

                            "\n\nSubnet Mask : " + subnetMask +

                            "\n\nNetwork : " +
                            longToIp(network) +

                            "\n\nBroadcast : " +
                            longToIp(broadcast) +

                            "\n\nFirst Host : " +
                            longToIp(firstHost) +

                            "\n\nLast Host : " +
                            longToIp(lastHost) +

                            "\n\nUsable Hosts : " + hosts
            );

        });

        btnFiberCalculate.setOnClickListener(v -> {

            double distance =
                    Double.parseDouble(
                            etDistance.getText().toString());

            int connector =
                    Integer.parseInt(
                            etConnector.getText().toString());

            int splice =
                    Integer.parseInt(
                            etSplice.getText().toString());

            double fiberLoss =
                    distance * 0.35;

            double connectorLoss =
                    connector * 0.5;

            double spliceLoss =
                    splice * 0.1;

            double totalLoss =
                    fiberLoss +
                            connectorLoss +
                            spliceLoss;

            tvFiberResult.setText(
                    "Fiber Loss : " + fiberLoss + " dB" +
                            "\nConnector Loss : " + connectorLoss + " dB" +
                            "\nSplice Loss : " + spliceLoss + " dB" +
                            "\nTotal Loss : " + totalLoss + " dB"
            );

        });

        return view;
    }

    private String getSubnetMask(int prefix){

        int mask = 0xffffffff << (32 - prefix);

        int value1 = (mask >>> 24) & 0xff;
        int value2 = (mask >>> 16) & 0xff;
        int value3 = (mask >>> 8) & 0xff;
        int value4 = mask & 0xff;

        return value1 + "." +
                value2 + "." +
                value3 + "." +
                value4;
    }

    private String longToIp(long ip){

        return ((ip >> 24) & 255) + "." +
                ((ip >> 16) & 255) + "." +
                ((ip >> 8) & 255) + "." +
                (ip & 255);

    }
}