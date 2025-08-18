package jsonplaceholder;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// import org.javers.common.collections.Arrays;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.learning.utils.ExcelUtil;
import com.learning.utils.JsonUtils;
import com.learning.utils.RestUtils;
import com.learning.utils.dummydatagenerator.UsingFaker;

import io.restassured.response.Response;

public class Posts {

    @DataProvider(name = "excelReading")
    public Iterator<LinkedHashMap<String, String>> getBasicData() throws IOException{
         List<LinkedHashMap<String,String>> dataFromExcel = ExcelUtil.getExcelDataAsListOfMap("payloadData","Sheet1" );
         Object[][] data = new Object[dataFromExcel.size()][1]; // 1 param = the Map
        for (int i = 0; i < dataFromExcel.size(); i++) {
            data[i][0] = dataFromExcel.get(i);
        }
        return dataFromExcel.iterator();
        //  return dataFromExcel;
    }
    @Test(dataProvider = "excelReading")
    public void getPosts(LinkedHashMap<String,String> rowData) throws StreamReadException, DatabindException, IOException {
        String endPoint = (String)JsonUtils.getTestData("baseUrl");
         System.out.println("Testing with " + rowData.get("Username") + " / " + rowData.get("Password"));
        // List<String> values = Arrays.asList(new String[]{"id","name"});
        String[] strAr = {"id"};
        // String name = data.get("Name");
        List<String> list = Arrays.asList(strAr);


        Map<String,Object> hm = UsingFaker.generateRandomValues(Arrays.asList("id"));
        String requestpaylod = "{"
                + "\"userId\":"+ hm.get("id")+","
                + "\"title\": \"dgldnvldnreprehenderit\","
                + "\"body\": \"quia et suscipit\\nsuscipit recusandae consequuntur expedita et cum\\nreprehenderit molestiae ut ut quas totam\\nnostrum rerum est autem sunt rem eveniet architecto\""
                + "}";

        HashMap<String, String> headers = new HashMap<>();
        Response res = RestUtils.performPost(endPoint, requestpaylod, headers);
        System.out.println("Bye-----------------------------" + res.statusCode());
        Assert.assertEquals(res.statusCode(),201);
    }
}
