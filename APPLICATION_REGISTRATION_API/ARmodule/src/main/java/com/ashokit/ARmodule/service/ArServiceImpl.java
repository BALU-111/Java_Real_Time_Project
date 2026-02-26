package com.ashokit.ARmodule.service;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeanUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.ashokit.ARmodule.binding.CitizenApp;
import com.ashokit.ARmodule.entity.CitizenAppEntity;
import com.ashokit.ARmodule.repo.CitizenAppRepository;





@Service
public class ArServiceImpl implements ArService {
	
	@Autowired
	private CitizenAppRepository car;

	@Override
	public Integer createApplication(CitizenApp app) {
     String url="https://d8be51d8-e0ae-4b96-a0e5-8a05970ab0cc-00-du7amiogkdv2.sisko.replit.dev/ssn/{ssn}";
//this is resttemplate which is outdated in realtime because it can make only synchronous calls 
//cant make ashynchronous calls 
//webclient replaced resttemplate which can make both synchronous and ashynchronous calls
//     RestTemplate rt=new RestTemplate();
//     ResponseEntity<String> forEntity = rt.getForEntity(url,String.class,app.getSsn());
//		String state = forEntity.getBody();
     //the WebClient is interface so we cannot create objects for it
     //so to create instance for it we use create() method
     //to make asynchronous calls use .subscribe()
       WebClient webclient=WebClient.create();
                        
						String state = webclient.get()//sending get request
								     .uri(url,app.getSsn())//it represents the to which url our api communicating with
                                    .retrieve()//to retrieve response
                                    .bodyToMono(String.class)//it represents response type
                                    .block();//to make synchronous calls
		
		if("New Jersey".equals(state) ) {
			CitizenAppEntity entity=new CitizenAppEntity();
			BeanUtils.copyProperties(app,entity);
			entity.setStateName(state);
			CitizenAppEntity save = car.save(entity);
			
			return save.getAppId();
		}
		return 0;
	}

}
